package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.BluePearlParser;

/**
 * A descriptor for the Blue Pearl Visual Verification Suite.
 *
 * @author Simon Matthews
 */
class BluePearlDescriptor extends ParserDescriptor {

    private static final String ID = "bluepearl";

    private static final String NAME = "Blue Pearl Visual Verification Suite";

    BluePearlDescriptor() {
        super(ID, NAME);
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
