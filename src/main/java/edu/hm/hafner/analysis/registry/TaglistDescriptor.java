package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.TaglistParser;

/**
 * A descriptor for the Taglist Maven Plugin.
 *
 * @author Lorenz Munsch
 */
class TaglistDescriptor extends ParserDescriptor {

    private static final String ID = "taglist";

    private static final String NAME = "Maven Taglist Plugin";

    TaglistDescriptor() {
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
