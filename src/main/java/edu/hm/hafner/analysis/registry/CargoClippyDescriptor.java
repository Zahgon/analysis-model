package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.CargoClippyParser;

/**
 * A descriptor for Cargo Clippy.
 *
 * @author Ullrich Hafner
 */
class CargoClippyDescriptor extends ParserDescriptor {

    private static final String ID = "clippy";

    private static final String NAME = "Cargo Clippy";

    CargoClippyDescriptor() {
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
