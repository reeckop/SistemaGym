package gym.reportes;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

/** Escribe un libro Open XML con las filas del reporte. */
final class ExportadorReporte {
    private static final String HOJA = "http://schemas.openxmlformats.org/spreadsheetml/2006/main";
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm");

    /**
     * Crea una instancia de exportador reporte.
     */
    private ExportadorReporte() {
    }

    /**
     * Guarda la operación solicitada.
     * @param destino valor de destino que se utilizará en la operación.
     * @param filas valor de filas que se utilizará en la operación.
     * @throws IOException si ocurre un error durante la operación.
     */
    static void guardar(Path destino, List<FilaReporte> filas) throws IOException {
        Path temporal = Files.createTempFile(destino.toAbsolutePath().getParent(), "reporte-", ".tmp");
        try {
            escribirLibro(temporal, filas);
            Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporal);
        }
    }

    /**
     * Escribe el archivo de reporte con el formato de hoja de cálculo.
     * @param destino valor de destino que se utilizará en la operación.
     * @param filas valor de filas que se utilizará en la operación.
     * @throws IOException si ocurre un error durante la operación.
     */
    private static void escribirLibro(Path destino, List<FilaReporte> filas) throws IOException {
        try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(destino))) {
            agregar(zip, "[Content_Types].xml", """
                    <Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
                      <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
                      <Default Extension="xml" ContentType="application/xml"/>
                      <Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/>
                      <Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>
                    </Types>
                    """);
            agregar(zip, "_rels/.rels", """
                    <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                      <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/>
                    </Relationships>
                    """);
            agregar(zip, "xl/workbook.xml", """
                    <workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"
                              xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
                      <sheets><sheet name="Reporte de ventas" sheetId="1" r:id="rId1"/></sheets>
                    </workbook>
                    """);
            agregar(zip, "xl/_rels/workbook.xml.rels", """
                    <Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
                      <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/>
                    </Relationships>
                    """);
            zip.putNextEntry(new ZipEntry("xl/worksheets/sheet1.xml"));
            XMLStreamWriter xml = XMLOutputFactory.newFactory().createXMLStreamWriter(zip, "UTF-8");
            xml.writeStartDocument("UTF-8", "1.0");
            xml.writeStartElement("worksheet");
            xml.writeDefaultNamespace(HOJA);
            xml.writeStartElement("sheetData");
            escribirFila(xml, (Object[]) FilaReporte.COLUMNAS);
            for (FilaReporte fila : filas) {
                escribirFila(xml, fila.usuario(), fila.nombre(), fila.membresia(),
                        fila.fecha() == null ? "" : FECHA.format(fila.fecha()), fila.tipo(),
                        fila.cantidad(), fila.total(), fila.metodo());
            }
            xml.writeEndElement();
            xml.writeEndElement();
            xml.writeEndDocument();
            xml.close();
            zip.closeEntry();
        } catch (XMLStreamException ex) {
            throw new IOException("No se pudo escribir el libro de Excel.", ex);
        }
    }

    /**
     * Agrega la operación solicitada.
     * @param zip valor de zip que se utilizará en la operación.
     * @param nombre valor de nombre que se utilizará en la operación.
     * @param xml valor de xml que se utilizará en la operación.
     * @throws IOException si ocurre un error durante la operación.
     */
    private static void agregar(ZipOutputStream zip, String nombre, String xml) throws IOException {
        zip.putNextEntry(new ZipEntry(nombre));
        zip.write(xml.getBytes(StandardCharsets.UTF_8));
        zip.closeEntry();
    }

    /**
     * Escribe las celdas de una fila en el reporte.
     * @param xml valor de xml que se utilizará en la operación.
     * @param celdas valor de celdas que se utilizará en la operación.
     * @throws XMLStreamException si ocurre un error durante la operación.
     */
    private static void escribirFila(XMLStreamWriter xml, Object... celdas) throws XMLStreamException {
        xml.writeStartElement("row");
        for (Object valor : celdas) {
            xml.writeStartElement("c");
            if (valor instanceof Number numero && Double.isFinite(numero.doubleValue())) {
                xml.writeStartElement("v");
                xml.writeCharacters(numero.toString());
                xml.writeEndElement();
            } else if (valor != null) {
                xml.writeAttribute("t", "inlineStr");
                xml.writeStartElement("is");
                xml.writeStartElement("t");
                xml.writeCharacters(valor.toString().replaceAll("[\\x00-\\x08\\x0B\\x0C\\x0E-\\x1F\\uFFFE\\uFFFF]", ""));
                xml.writeEndElement();
                xml.writeEndElement();
            }
            xml.writeEndElement();
        }
        xml.writeEndElement();
    }
}
