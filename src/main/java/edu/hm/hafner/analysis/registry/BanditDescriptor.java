package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.violations.BanditAdapter;

/**
 * A descriptor for the Bandit.
 *
 * @author Ullrich Hafner
 */
class BanditDescriptor extends ParserDescriptor {

    private static final String ID = "bandit";

    private static final String NAME = "Bandit";

    BanditDescriptor() {
        super(ID, NAME);
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
