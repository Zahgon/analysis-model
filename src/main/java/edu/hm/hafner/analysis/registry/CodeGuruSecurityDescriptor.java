package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.CodeGuruSecurityParser;

/**
 * A descriptor for AWS CodeGuru Security.
 *
 * @author Akash Manna
 */
class CodeGuruSecurityDescriptor extends ParserDescriptor {

    private static final String ID = "codeguru-security";

    private static final String NAME = "AWS CodeGuru Security";

    CodeGuruSecurityDescriptor() {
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
