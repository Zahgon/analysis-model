package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.SimulinkCheckParser;

/**
 * A descriptor for Simulink Check tool by Mathworks.
 *
 * @author Eva Habeeb
 */
class SimulinkCheckDescriptor extends ParserDescriptor {

    private static final String ID = "simulink-check-parser";

    private static final String NAME = "Simulink Check Tool";

    SimulinkCheckDescriptor() {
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
