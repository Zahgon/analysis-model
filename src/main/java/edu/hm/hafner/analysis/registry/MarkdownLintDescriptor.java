package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.MarkdownLintParser;

/**
 * A descriptor for markdownlint JSON reports.
 *
 * @author Akash Manna
 */
class MarkdownLintDescriptor extends ParserDescriptor {

    private static final String ID = "markdownlint";

    private static final String NAME = "MarkdownLint";

    MarkdownLintDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
