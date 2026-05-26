package edu.hm.hafner.analysis.registry;

/**
 * A descriptor for SpotBugs.
 *
 * @author Lorenz Munsch
 */
class SpotBugsDescriptor extends FindBugsDescriptor {

    private static final String ID = "spotbugs";

    private static final String NAME = "SpotBugs";

    SpotBugsDescriptor() {
        super(ID, NAME);
    }

    @Override
    public String getPattern() {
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
