package edu.hm.hafner.analysis.parser;

import java.io.Serial;
import org.apache.commons.lang3.StringUtils;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;

/**
 * Parser for Lint.
 *
 * @author Gavin Mogan
 */
public class LintParser extends IssueParser {

    @Serial
    private static final long serialVersionUID = 3341424685245834156L;

    private static final String FILE = "file";

    @Override
    public Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handles parsing.
     */
    static class JsLintXmlSaxParser extends DefaultHandler {

        private static final String ISSUE = "issue";

        private static final String ERROR = "error";

        private final Report report;

        private String fileName = StringUtils.EMPTY;

        /**
         * Categories.
         */
        static final String CATEGORY_PARSING = "Parsing";

        static final String CATEGORY_UNDEFINED_VARIABLE = "Undefined Variable";

        static final String CATEGORY_FORMATTING = "Formatting";

        private final IssueBuilder issueBuilder;

        JsLintXmlSaxParser(final Report report) {
            super();
            this.report = report;
            issueBuilder = new IssueBuilder();
        }

        @Override
        public void startElement(final String namespaceURI, final String localName, final String key, final Attributes atts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void createWarning(final Attributes attributes) {
            var category = StringUtils.EMPTY;
            var priority = Severity.WARNING_NORMAL;
            var message = extractFrom(attributes, "reason", "message");
            if (message.startsWith("Expected")) {
                priority = Severity.WARNING_HIGH;
                category = CATEGORY_PARSING;
            } else if (message.endsWith(" is not defined.")) {
                priority = Severity.WARNING_HIGH;
                category = CATEGORY_UNDEFINED_VARIABLE;
            } else if (message.contains("Mixed spaces and tabs")) {
                priority = Severity.WARNING_LOW;
                category = CATEGORY_FORMATTING;
            } else if (message.contains("Unnecessary semicolon")) {
                category = CATEGORY_FORMATTING;
            } else if (message.contains("is better written in dot notation")) {
                category = CATEGORY_FORMATTING;
            }
            issueBuilder.setFileName(fileName).setLineStart(attributes.getValue("line")).setColumnStart(extractFrom(attributes, "column", "char")).setCategory(category).setMessage(message).setSeverity(priority);
            report.add(issueBuilder.buildAndClean());
        }

        private String extractFrom(final Attributes atts, final String first, final String second) {
            var value = atts.getValue(first);
            if (StringUtils.isEmpty(value)) {
                value = atts.getValue(second);
            }
            return value;
        }

        private boolean isLintDerivate(final String key) {
            return key != null && key.contains("lint");
        }

        @Override
        public void endDocument() throws SAXException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
