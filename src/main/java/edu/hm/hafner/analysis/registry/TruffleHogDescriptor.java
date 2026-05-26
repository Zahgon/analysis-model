package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.TruffleHogParser;

/**
 * A descriptor for TruffleHog secret detection scanner.
 *
 * @author Akash Manna
 */
class TruffleHogDescriptor extends ParserDescriptor {

    private static final String ID = "truffleHog";

    private static final String NAME = "TruffleHog";

    TruffleHogDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueType getType() {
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

    @Override
    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
