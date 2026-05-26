package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.AnchoreCtlParser;
import static j2html.TagCreator.*;

/**
 * Descriptor for the AnchoreCTL vulnerability report parser.
 */
class AnchoreCtlDescriptor extends ParserDescriptor {

    private static final String ID = "anchore-ctl";

    private static final String NAME = "AnchoreCTL";

    AnchoreCtlDescriptor() {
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

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
