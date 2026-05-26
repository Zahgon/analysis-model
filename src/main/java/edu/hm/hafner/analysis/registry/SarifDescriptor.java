package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.violations.SarifAdapter;

/**
 * A descriptor for the SARIF parser.
 *
 * @author Ullrich Hafner
 */
class SarifDescriptor extends ParserDescriptor {

    private static final String ID = "sarif";

    private static final String NAME = "SARIF";

    SarifDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
