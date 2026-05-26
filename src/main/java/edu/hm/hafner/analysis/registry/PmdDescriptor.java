package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.PmdMessages;
import edu.hm.hafner.analysis.parser.PmdParser;
import edu.hm.hafner.analysis.util.Deferred;

/**
 * A descriptor for the Pmd warnings.
 *
 * @author Lorenz Munsch
 */
class PmdDescriptor extends ParserDescriptor {

    private static final String ID = "pmd";

    private static final String NAME = "PMD";

    private final Deferred<PmdMessages> messages = new Deferred<>(PmdMessages::new);

    PmdDescriptor() {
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
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription(final Issue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
