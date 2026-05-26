package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.SqlFluffParser;

/**
 * Descriptor for SQLFluff JSON reports.
 *
 * @author Akash Manna
 */
class SqlFluffDescriptor extends ParserDescriptor {

    private static final String ID = "sqlfluff";

    private static final String NAME = "SQLFluff";

    SqlFluffDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
