package db.bundestag.digital.htmlexport;

import db.bundestag.digital.data.Abgeordnete;
import db.bundestag.digital.data.Rede;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 *  Defines the method for exporting deputies and speeches to HTML.
 * @author Fatih Mirza
 */
public interface HtmlExport {
    /**
     * Writes deputies and their speeches to an HTML file.
     * @param abgeordneteRedeMap deputies and speeches grouped by party
     * @param outputhPath path to the output file
     * @throws IOException if the file cannot be written
     */
    void exportHtml (Map<String, Map<Abgeordnete, List<Rede>>> abgeordneteRedeMap, Path outputhPath) throws IOException;
}
