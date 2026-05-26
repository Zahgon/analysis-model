package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.violations.CoverityAdapter;

/**
 * A descriptor for Coverity.
 *
 * @author Ullrich Hafner
 */
class CoverityDescriptor extends ParserDescriptor {

    private static final String ID = "coverity";

    private static final String NAME = "Coverity Scan";

    CoverityDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
