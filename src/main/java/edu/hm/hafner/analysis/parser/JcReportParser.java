package edu.hm.hafner.analysis.parser;

import org.xml.sax.SAXException;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.SecureDigester;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.IOException;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * JcReportParser-Class. This class parses from the jcReport.xml and creates warnings from its content.
 *
 * @author Johann Vierthaler, johann.vierthaler@web.de
 */
public class JcReportParser extends IssueParser {

    @Serial
    private static final long serialVersionUID = -1302787609831475403L;

    @Override
    public Report parseReport(final ReaderFactory reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Report-Object out of the content within the JcReport.xml.
     *
     * @param readerFactory
     *         the Reader-object that is the source to build the Report-Object.
     *
     * @return the finished Report-Object that creates the Warnings.
     * @throws ParsingException
     *         due to digester.parse(new InputSource(source))
     */
    JcReport createReport(final ReaderFactory readerFactory) throws ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * File-Class. Stores field to create a warning. It represents the File-Tags within the report.xml. The
     * Java-Bean-Conformity was chosen due to the digesters style of assigning.
     *
     * @author Johann Vierthaler, johann.vierthaler@web.de
     */
    @SuppressWarnings("PMD.DataClass")
    public static class File {

        @CheckForNull
        private String name;

        @CheckForNull
        private String packageName;

        @CheckForNull
        private String srcdir;

        private final List<Item> items = new ArrayList<>();

        /**
         * These properties are not used to create Warnings. It was decided to keep them available when Jenkins is modified
         * and needs access to these fields;
         */
        @CheckForNull
        private String level;

        @CheckForNull
        private String loc;

        @CheckForNull
        private String classname;

        /**
         * Getter for the Item-Collection.
         *
         * @return unmodifiable collection of Item-Objects
         */
        public List<Item> getItems() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds an Item-Object to the collection items.
         *
         * @param item add this item.
         */
        public void addItem(final Item item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for className-Field.
         *
         * @return String className.
         */
        @CheckForNull
        public String getClassname() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for className-Field.
         *
         * @param classname lassNamesetter
         */
        public void setClassname(@CheckForNull final String classname) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for level-Field.
         *
         * @return level
         */
        @CheckForNull
        public String getLevel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for level-Field.
         *
         * @param level set level
         */
        public void setLevel(@CheckForNull final String level) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for loc-Field.
         *
         * @return loc loc
         */
        @CheckForNull
        public String getLoc() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for loc-Field.
         *
         * @param loc locsetter
         */
        public void setLoc(@CheckForNull final String loc) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for name-Field.
         *
         * @return name name
         */
        @CheckForNull
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for Name-Field.
         *
         * @param name name
         */
        public void setName(@CheckForNull final String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for packageName-Field.
         *
         * @return packageName packageName.
         */
        @CheckForNull
        public String getPackageName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for packageName-Field.
         *
         * @param packageName packageName Setter
         */
        public void setPackageName(@CheckForNull final String packageName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for srcdir-Field.
         *
         * @return srcdir srcdir.
         */
        @CheckForNull
        public String getSrcdir() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for srcdir-Field.
         *
         * @param srcdir srcdir
         */
        public void setSrcdir(@CheckForNull final String srcdir) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * This the Item-Class The Java-Bean-Conformity was chosen due to the digesters style of assigning. It represents the
     * Item-Tags within the report.xml. Items have properties, that are mandatory to create a warning.
     *
     * @author Johann Vierthaler, johann.vierthaler@web.de
     */
    @SuppressWarnings("PMD.DataClass")
    public static class Item {

        @CheckForNull
        private String column;

        @CheckForNull
        private String findingtype;

        @CheckForNull
        private String line;

        @CheckForNull
        private String message;

        @CheckForNull
        private String origin;

        @CheckForNull
        private String severity;

        @CheckForNull
        private String endcolumn;

        /**
         * Although this property is not used. It was decided to keep it available when Jenkins is modified and needs access
         * to this field;
         */
        @CheckForNull
        private String endline;

        /**
         * Getter for column-Field.
         *
         * @return column string
         */
        @CheckForNull
        public String getColumn() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for Column-Field.
         *
         * @param column setter
         */
        public void setColumn(@CheckForNull final String column) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for findingtype-Field.
         *
         * @return findingtype getter
         */
        @CheckForNull
        public String getFindingtype() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for findingtype-Field.
         *
         * @param findingtype setter
         */
        public void setFindingtype(@CheckForNull final String findingtype) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for line-Field.
         *
         * @return line getter
         */
        @CheckForNull
        public String getLine() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for line-Field.
         *
         * @param line setter
         */
        public void setLine(@CheckForNull final String line) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for message-Field.
         *
         * @return message getter
         */
        @CheckForNull
        public String getMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for message-Field.
         *
         * @param message setter
         */
        public void setMessage(@CheckForNull final String message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for origin-Field.
         *
         * @return origin getter
         */
        @CheckForNull
        public String getOrigin() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for origin-Field.
         *
         * @param origin setter
         */
        public void setOrigin(@CheckForNull final String origin) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for severity-Field.
         *
         * @return severity getter
         */
        @CheckForNull
        public String getSeverity() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for severtiy-Field.
         *
         * @param severity setter
         */
        public void setSeverity(@CheckForNull final String severity) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for endline-Field.
         *
         * @return endline getter
         */
        @CheckForNull
        public String getEndline() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for endline-Field.
         *
         * @param endline setter
         */
        public void setEndline(@CheckForNull final String endline) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Getter for endcolumn-Field.
         *
         * @return endcolumn getter
         */
        @CheckForNull
        public String getEndcolumn() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for endcolumn-Field.
         *
         * @param endcolumn setter
         */
        public void setEndcolumn(@CheckForNull final String endcolumn) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * This is the Report-Class. It is mandatory to create Warnings. It represents the outer-most node within the
     * report.xml.
     *
     * @author Johann Vierthaler, johann.vierthaler@web.de
     */
    @SuppressFBWarnings("EI")
    public static class JcReport {

        private List<File> files = new ArrayList<>();

        /**
         * Returns an unmodifiable Collection.
         *
         * @return files getter
         */
        public List<File> getFiles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Setter for the List files.
         *
         * @param files a list of files.
         */
        public void setFiles(final List<File> files) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a new File to the Collection.
         *
         * @param file setter
         */
        public void addFile(final File file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
