package edu.hm.hafner.analysis.parser;

import org.apache.commons.digester3.Digester;
import edu.hm.hafner.analysis.DuplicationGroup;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * A parser for Reshaper Dupfinder XML files.
 *
 * @author Rafal Jasica
 */
public class DupFinderParser extends AbstractDryParser<DupFinderParser.Duplicate> {

    /**
     * Unique ID of this class.
     */
    @Serial
    private static final long serialVersionUID = 1357147358617711901L;

    /**
     * Creates a new instance of {@link DupFinderParser}.
     *
     * @param highThreshold
     *         minimum number of duplicate lines for high priority warnings
     * @param normalThreshold
     *         minimum number of duplicate lines for normal priority warnings
     */
    public DupFinderParser(final int highThreshold, final int normalThreshold) {
        super(highThreshold, normalThreshold);
    }

    /**
     * Creates a new instance of {@link DupFinderParser}. The {@code highThreshold} is set to 50, the {@code normalThreshold}
     * is set to 25.
     */
    public DupFinderParser() {
        super(50, 25);
    }

    @Override
    protected void configureParser(final Digester digester) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Report convertDuplicationsToIssues(final List<Duplicate> duplications, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Java Bean class for a Reshaper DupFinder duplicate.
     *
     * @author Rafal Jasica
     */
    public static class Duplicate {

        /**
         * The duplicated cost.
         */
        private int cost;

        /**
         * All files of this duplication.
         */
        private final List<Fragment> fragments = new ArrayList<>();

        /**
         * Returns the duplicate cost.
         *
         * @return the duplicate cost
         */
        public int getCost() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the duplicate cost to the specified value.
         *
         * @param cost the value to set
         */
        public void setCost(final int cost) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Adds a new file to this duplication.
         *
         * @param file
         *            the new file
         */
        public void addFragment(final Fragment file) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns all files of the duplication. The returned collection is
         * read-only.
         *
         * @return all files
         */
        public Collection<Fragment> getFragments() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class for a Reshaper DupFinder fragment.
     *
     * @author Rafal Jasica
     */
    @SuppressWarnings("PMD.DataClass")
    @SuppressFBWarnings("EI")
    public static class Fragment {

        @CheckForNull
        private String fileName;

        @CheckForNull
        private String text;

        @CheckForNull
        private Range lineRange;

        @CheckForNull
        private Range offsetRange;

        /**
         * Returns the file name.
         *
         * @return the path of this file
         */
        @CheckForNull
        public String getFileName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the file name to the specified value.
         *
         * @param fileName the value to set
         */
        public void setFileName(@CheckForNull final String fileName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the text.
         *
         * @return the text
         */
        @CheckForNull
        public String getText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the text to the specified value.
         *
         * @param text the value to set
         */
        public void setText(@CheckForNull final String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the line range.
         *
         * @return the line range
         */
        public Range getLineRange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the line range to the specified value.
         *
         * @param lineRange the value to set
         */
        public void setLineRange(@CheckForNull final Range lineRange) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the offset range.
         *
         * @return the offset range
         */
        @CheckForNull
        public Range getOffsetRange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the offset range to the specified value.
         *
         * @param offsetRange the value to set
         */
        public void setOffsetRange(@CheckForNull final Range offsetRange) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Java Bean class for a Reshaper DupFinder range.
     *
     * @author Rafal Jasica
     */
    @SuppressWarnings("PMD.DataClass")
    public static class Range {

        private int start;

        private int end;

        /**
         * Returns the start.
         *
         * @return the start
         */
        public int getStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the start to the specified value.
         *
         * @param start the value to set
         */
        public void setStart(final int start) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Returns the line range start.
         *
         * @return the line range start
         */
        public int getEnd() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the end to the specified value.
         *
         * @param end the value to set
         */
        public void setEnd(final int end) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
