package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.CfnNagParser;

/**
 * A descriptor for CFN-Nag JSON reports.
 *
 * @author Akash Manna
 */
class CfnNagDescriptor extends ParserDescriptor {

    private static final String ID = "cfn-nag";

    private static final String NAME = "CFN-Nag";

    CfnNagDescriptor() {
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
