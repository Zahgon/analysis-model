package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.FlawfinderParser;

/**
 * A descriptor for Flawfinder.
 *
 * @author Lorenz Munsch
 */
class FlawfinderDescriptor extends ParserDescriptor {

    private static final String ID = "flawfinder";

    private static final String NAME = "FlawFinder";

    FlawfinderDescriptor() {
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
    public IssueType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
