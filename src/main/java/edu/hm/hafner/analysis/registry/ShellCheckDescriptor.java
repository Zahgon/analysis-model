package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.ShellCheckParser;

/**
 * A descriptor for ShellCheck JSON reports.
 *
 * @author Akash Manna
 */
class ShellCheckDescriptor extends ParserDescriptor {

    private static final String ID = "shellcheck";

    private static final String NAME = "ShellCheck";

    ShellCheckDescriptor() {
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

    @Override
    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
