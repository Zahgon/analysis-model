package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.IarCstatParser;

/**
 * A descriptor for the IAR C-Stat static analysis tool.
 *
 * @author Lorenz Munsch
 */
class IarCstatDescriptor extends ParserDescriptor {

    private static final String ID = "iar-cstat";

    private static final String NAME = "IAR C-STAT";

    IarCstatDescriptor() {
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
}
