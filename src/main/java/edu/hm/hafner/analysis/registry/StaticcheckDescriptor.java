package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.StaticcheckParser;

/**
 * A descriptor for Staticcheck JSON reports.
 *
 * @author Akash Manna
 */
class StaticcheckDescriptor extends ParserDescriptor {

    private static final String ID = "staticcheck";

    private static final String NAME = "Staticcheck";

    StaticcheckDescriptor() {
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
