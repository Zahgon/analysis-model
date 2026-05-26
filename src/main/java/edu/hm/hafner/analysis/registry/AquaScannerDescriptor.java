package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.AquaScannerParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for Aqua Scanner.
 *
 * @author Juri Duval
 */
class AquaScannerDescriptor extends ParserDescriptor {

    private static final String ID = "scannercli";

    private static final String NAME = "Aqua Scanner";

    AquaScannerDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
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

    @Override
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
