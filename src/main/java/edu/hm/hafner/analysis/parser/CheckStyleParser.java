package edu.hm.hafner.analysis.parser;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.commons.beanutils.MethodUtils;
import org.apache.commons.digester3.NodeCreateRule;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.SecureDigester;
import edu.hm.hafner.util.SecureXmlParserFactory;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import java.io.Serial;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * A parser for Checkstyle XML files.
 *
 * @author Ullrich Hafner
 */
public class CheckStyleParser extends IssueParser {

    @Serial
    private static final long serialVersionUID = -3187275729854832128L;

    @Override
    public boolean accepts(final ReaderFactory readerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the internal structure to the annotations API.
     *
     * @param collection
     *         the internal maven module
     *
     * @return a maven module of the annotations API
     */
    private Report convert(final CheckStyle collection) {
        try (var issueBuilder = new IssueBuilder()) {
            var report = new Report();
            for (File file : collection.getFiles()) {
                if (isValidWarning(file)) {
                    for (Error error : file.getErrors()) {
                        issueBuilder.guessSeverity(error.getSeverity());
                        var source = error.getSource();
                        issueBuilder.setType(getType(source));
                        issueBuilder.setCategory(getCategory(source));
                        issueBuilder.setMessage(error.getMessage());
                        issueBuilder.setLineStart(error.getLine());
                        issueBuilder.setFileName(file.getName());
                        issueBuilder.setColumnStart(error.getColumn());
                        report.add(issueBuilder.buildAndClean());
                    }
                }
            }
            return report;
        }
    }

    @CheckForNull
    private String getCategory(@CheckForNull final String source) {
        return StringUtils.capitalize(getType(StringUtils.substringBeforeLast(source, ".")));
    }

    @CheckForNull
    private String getType(@CheckForNull final String source) {
        if (Strings.CS.contains(source, ".")) {
            return StringUtils.substringAfterLast(source, ".");
        }
        return source;
    }

    /**
     * Returns {@code true} if this warning is valid or {@code false} if the warning can't be processed by the
     * checkstyle plug-in.
     *
     * @param file
     *         the file to check
     *
     * @return {@code true} if this warning is valid
     */
    private boolean isValidWarning(final File file) {
        return !Strings.CS.endsWith(file.getName(), "package.html");
    }

    /**
     * Java Bean class for a file of the Checkstyle format.
     *
     * @author Ullrich Hafner
     */
    public static class File {

        /**
         * Name of the file.
         */
        @CheckForNull
        private String name;

        /**
         * All errors of this file.
         */
        private final List<Error> errors = new ArrayList<>();

        /**
         * Adds a new violation to this file.
         *
         * @param violation
         *            the new violation
         */
        public void addError(final Error violation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns all violations of this file. The returned collection is
         * read-only.
         *
         * @return all violations in this file
         */
        public Collection<Error> getErrors() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the name of this file.
         *
         * @return the name of this file
         */
        @CheckForNull
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the name of this file to the specified value.
         *
         * @param name the value to set
         */
        public void setName(@CheckForNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class for a violation of the Checkstyle format.
     *
     * @author Ullrich Hafner
     */
    @SuppressWarnings({ "all", "JavaLangClash" })
    public static class Error {

        @CheckForNull
        private String source;

        @CheckForNull
        private String severity;

        @CheckForNull
        private String message;

        private int line;

        private int column;

        public int getColumn() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setColumn(final int column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CheckForNull
        public String getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSource(final String source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CheckForNull
        public String getSeverity() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSeverity(final String severity) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @CheckForNull
        public String getMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setMessage(final String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getLine() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLine(final int line) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class for a errors collection of the Checkstyle format.
     *
     * @author Ullrich Hafner
     */
    public static class CheckStyle {

        /**
         * All files of this violations collection.
         */
        private final List<File> files = new ArrayList<>();

        /**
         * Adds a new file to this bug collection.
         *
         * @param file the file to add
         */
        public void addFile(final File file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns all files of this violations collection. The returned collection is
         * read-only.
         *
         * @return all files of this bug collection
         */
        public Collection<File> getFiles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class representing a Checkstyle rule.
     *
     * @author Ullrich Hafner
     */
    @SuppressWarnings("PMD.DataClass")
    public static class Rule {

        /**
         * Description to indicate that the rules stored in this plug-in don't match with the generators version.
         */
        static final String UNDEFINED_DESCRIPTION = StringUtils.EMPTY;

        /**
         * The name of the subsection that defines a description in the docbook files.
         */
        private static final String DESCRIPTION_SUBSECTION_NAME = "Description";

        @CheckForNull
        private String name;

        @CheckForNull
        private String description;

        /**
         * Instantiates a new rule.
         */
        public Rule() {
            // nothing to do
        }

        /**
         * Instantiates a new rule.
         *
         * @param name
         *         the name of the rule
         */
        public Rule(@CheckForNull final String name) {
            this.name = name;
            description = UNDEFINED_DESCRIPTION;
        }

        /**
         * Returns the name of this rule.
         *
         * @return the name
         */
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the name of this rule.
         *
         * @param name
         *         the name
         */
        public void setName(@CheckForNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the description of this rule.
         *
         * @return the description
         */
        public String getDescription() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the description of this rule. The description is only set if the topic is a description.
         *
         * @param topic
         *         the topic that might contain the description
         */
        @SuppressFBWarnings("IMPROPER_UNICODE")
        public void setDescription(final Topic topic) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class representing a DocBook subsection.
     *
     * @author Ullrich Hafner
     */
    @SuppressWarnings("PMD.DataClass")
    public static class Topic {

        @CheckForNull
        private String name;

        @CheckForNull
        private String value;

        /**
         * Returns the name of this topic.
         *
         * @return the name
         */
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the name of this topic.
         *
         * @param name
         *         the name
         */
        public void setName(@CheckForNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the value of this topic.
         *
         * @return the value
         */
        public String getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the value of this topic.
         *
         * @param value
         *         the value
         */
        public void setValue(@CheckForNull final String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Digester rule to parse the actual content of a DocBook subsection node. Does not interpret XML elements that are
     * children of a subsection.
     *
     * @author Ullrich Hafner
     */
    public static class TopicRule extends NodeCreateRule {

        /**
         * Instantiates a new topic rule.
         *
         * @throws ParserConfigurationException
         *         the parser configuration exception
         */
        TopicRule() throws ParserConfigurationException {
            super(Node.ELEMENT_NODE);
        }

        @Override
        public void end(final String namespace, final String name) throws TransformerException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Extracts the node content. Basically returns every character in the subsection element.
         *
         * @param subsection
         *         the subsection of a rule
         *
         * @return the node content
         * @throws TransformerException
         *         in case of an error
         */
        private String extractNodeContent(final Element subsection) throws TransformerException {
            var content = new StringWriter();
            var transformer = new SecureXmlParserFactory().createTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.transform(new DOMSource(subsection), new StreamResult(content));
            var text = content.toString();
            var prefixRemoved = StringUtils.substringAfter(text, ">");
            var suffixRemoved = StringUtils.substringBeforeLast(prefixRemoved, "<");
            var endSourceRemoved = Strings.CS.replace(suffixRemoved, "</source>", "</code></pre>");
            return Strings.CS.replace(endSourceRemoved, "<source>", "<pre><code>");
        }
    }
}
