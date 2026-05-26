package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.PyLintDescriptions;
import edu.hm.hafner.analysis.parser.PyLintParser;
import edu.hm.hafner.analysis.util.Deferred;

/**
 * A descriptor for the PyLint.
 *
 * @author Lorenz Munsch
 */
class PyLintDescriptor extends ParserDescriptor {

    private static final String ID = "pylint";

    private static final String NAME = "Pylint";

    private final Deferred<PyLintDescriptions> messages = new Deferred<>(PyLintDescriptions::new);

    PyLintDescriptor() {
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
    public String getDescription(final Issue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
