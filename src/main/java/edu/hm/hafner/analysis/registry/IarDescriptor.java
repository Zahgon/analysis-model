package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.IarParser;

/**
 * A descriptor for the IAR C/C++ compiler.
 *
 * @author Lorenz Munsch
 */
class IarDescriptor extends ParserDescriptor {

    private static final String ID = "iar";

    private static final String NAME = "IAR Compiler (C/C++)";

    IarDescriptor() {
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
