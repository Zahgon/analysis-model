package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.MsBuildParser;

/**
 * A descriptor for the PC-Lint Tool.
 *
 * @author Lorenz Munsch
 */
class PcLintDescriptor extends ParserDescriptor {

    private static final String ID = "pclint";

    private static final String NAME = "PC-Lint Tool";

    PcLintDescriptor() {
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
