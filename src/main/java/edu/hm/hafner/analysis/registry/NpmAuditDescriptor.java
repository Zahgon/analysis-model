package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.parser.NpmAuditParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for npm audit.
 *
 * @author Ulrich Grave
 */
class NpmAuditDescriptor extends ParserDescriptor {

    private static final String ID = "npm-audit";

    private static final String NAME = "npm Audit";

    NpmAuditDescriptor() {
        super(ID, NAME);
    }

    @Override
    protected IssueParser create(Option... options) {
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
    public Report.IssueType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
