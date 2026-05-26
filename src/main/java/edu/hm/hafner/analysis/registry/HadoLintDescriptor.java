package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.HadoLintParser;

/**
 * A descriptor for {@code hadolint} json report.
 *
 * @author Lorenz Munsch
 */
class HadoLintDescriptor extends ParserDescriptor {

    private static final String ID = "hadolint";

    private static final String NAME = "HadoLint";

    HadoLintDescriptor() {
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
