package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.DupFinderParser;

/**
 * A descriptor for Resharper DupFinder.
 *
 * @author Lorenz Munsch
 */
class DupfinderDescriptor extends DryDescriptor {

    private static final String ID = "dupfinder";

    private static final String NAME = "Resharper DupFinder";

    DupfinderDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
