package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.PnpmAuditParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for pnpm audit.
 *
 * @author Fabian Kaupp - kauppfbi@gmail.com
 */
class PnpmAuditDescriptor extends ParserDescriptor {

    private static final String ID = "pnpm-audit";

    private static final String NAME = "pnpm Audit";

    PnpmAuditDescriptor() {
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

    @Override
    public String getIconUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IssueType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
