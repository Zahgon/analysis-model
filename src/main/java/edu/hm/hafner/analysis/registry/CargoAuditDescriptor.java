package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.CargoAuditParser;

/**
 * A descriptor for Cargo Audit security vulnerability scanner.
 *
 * @author Akash Manna
 */
class CargoAuditDescriptor extends ParserDescriptor {

    private static final String ID = "cargo-audit";

    private static final String NAME = "Cargo Audit";

    CargoAuditDescriptor() {
        super(ID, NAME);
    }

    @Override
    public IssueType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IssueParser create(final Option... options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHelp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
