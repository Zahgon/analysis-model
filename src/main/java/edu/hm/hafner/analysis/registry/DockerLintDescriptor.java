package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.DockerLintParser;

/**
 * A descriptor for {@code dockerfile_lint} json report.
 *
 * @author Lorenz Munsch
 */
class DockerLintDescriptor extends ParserDescriptor {

    private static final String ID = "dockerlint";

    private static final String NAME = "Dockerfile Lint";

    DockerLintDescriptor() {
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
