package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.CrossCoreEmbeddedStudioParser;

/**
 * A descriptor for CrossCore Embedded Studio from Analog Devices.
 */
class CrossCoreEmbeddedStudioDescriptor extends ParserDescriptor {

    private static final String ID = "crosscore-embedded-studio";

    private static final String NAME = "CrossCore Embedded Studio (CCES)";

    CrossCoreEmbeddedStudioDescriptor() {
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
