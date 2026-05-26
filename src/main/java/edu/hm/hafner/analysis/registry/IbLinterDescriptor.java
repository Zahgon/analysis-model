package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.CheckStyleParser;

/**
 * A descriptor for IbLinter. Delegates to {@link CheckStyleParser}.
 *
 * @author Lorenz Munsch
 */
class IbLinterDescriptor extends ParserDescriptor {

    private static final String ID = "iblinter";

    private static final String NAME = "IbLinter";

    IbLinterDescriptor() {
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
}
