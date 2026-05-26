package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.DoxygenParser;

/**
 * A descriptor for Doxygen.
 *
 * @author Lorenz Munsch
 */
class DoxygenDescriptor extends ParserDescriptor {

    private static final String ID = "doxygen";

    private static final String NAME = "Doxygen";

    DoxygenDescriptor() {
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
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
