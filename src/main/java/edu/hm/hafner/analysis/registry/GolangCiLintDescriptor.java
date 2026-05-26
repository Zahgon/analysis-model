package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.GolangCiLintParser;

/**
 * A descriptor for golangci-lint JSON reports.
 *
 * @author Akash Manna
 */
class GolangCiLintDescriptor extends ParserDescriptor {

    private static final String ID = "golangci-lint";

    private static final String NAME = "golangci-lint";

    GolangCiLintDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPattern() {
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
