package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.OtDockerLintParser;

/**
 * A descriptor for {@code ot-docker-lint} json report.
 *
 * @author Lorenz Munsch
 */
class OtDockerLintDescriptor extends ParserDescriptor {

    private static final String ID = "ot-docker-linter";

    private static final String NAME = "OT Docker Linter";

    OtDockerLintDescriptor() {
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
