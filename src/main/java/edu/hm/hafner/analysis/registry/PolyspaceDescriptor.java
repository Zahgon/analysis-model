package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.PolyspaceParser;

/**
 * A descriptor for Polyspace tool.
 *
 * @author Eva Habeeb
 */
class PolyspaceDescriptor extends ParserDescriptor {

    private static final String ID = "polyspace-parser";

    private static final String NAME = "Polyspace Tool";

    PolyspaceDescriptor() {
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

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
