package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.EmbeddedEngineerParser;

/**
 * A descriptor for the EmbeddedEngineer EA Code Generator tool.
 *
 * @author Eva Habeeb
 */
class EmbeddedEngineerDescriptor extends ParserDescriptor {

    private static final String ID = "embedded-engineer";

    private static final String NAME = "Embedded Engineer Tool";

    EmbeddedEngineerDescriptor() {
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
