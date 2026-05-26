package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.PvsStudioParser;

/**
 * A descriptor for the PVS-Studio static analyzer.
 *
 * @author Lorenz Munsch
 */
class PvsStudioDescriptor extends ParserDescriptor {

    private static final String ID = "pvs-studio";

    private static final String NAME = "PVS-Studio";

    PvsStudioDescriptor() {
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
