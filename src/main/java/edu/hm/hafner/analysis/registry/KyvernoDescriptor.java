package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.KyvernoParser;

/**
 * A descriptor for Kyverno policy validation JSON reports (OpenReports format).
 *
 * @author Akash Manna
 */
class KyvernoDescriptor extends ParserDescriptor {

    private static final String ID = "kyverno";

    private static final String NAME = "Kyverno";

    KyvernoDescriptor() {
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
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
