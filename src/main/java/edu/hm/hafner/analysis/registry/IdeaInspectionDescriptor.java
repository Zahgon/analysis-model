package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.IdeaInspectionParser;

/**
 * A descriptor for the IntelliJ IDEA Inspections.
 *
 * @author Lorenz Munsch
 */
class IdeaInspectionDescriptor extends ParserDescriptor {

    private static final String ID = "idea";

    private static final String NAME = "IntelliJ IDEA Inspections";

    IdeaInspectionDescriptor() {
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
}
