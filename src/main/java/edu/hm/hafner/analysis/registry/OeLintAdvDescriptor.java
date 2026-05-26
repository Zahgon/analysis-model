package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.OeLintAdvParser;

/**
 * Descriptor for oelint-adv.
 */
class OeLintAdvDescriptor extends ParserDescriptor {

    private static final String ID = "oelint-adv";

    private static final String NAME = ID;

    OeLintAdvDescriptor() {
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
