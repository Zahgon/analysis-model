package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.DScannerParser;

/**
 * A descriptor for DScanner.
 *
 * @author Lorenz Munsch
 */
class DScannerDescriptor extends ParserDescriptor {

    private static final String ID = "dscanner";

    private static final String NAME = "DScanner";

    DScannerDescriptor() {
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
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
