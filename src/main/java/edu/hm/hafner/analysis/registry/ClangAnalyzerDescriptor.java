package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.ClangAnalyzerPlistParser;

/**
 * A descriptor for the Clang parser.
 *
 * @author Lorenz Munsch
 */
class ClangAnalyzerDescriptor extends ParserDescriptor {

    private static final String ID = "clang-analyzer";

    private static final String NAME = "Clang Analyzer";

    ClangAnalyzerDescriptor() {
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
