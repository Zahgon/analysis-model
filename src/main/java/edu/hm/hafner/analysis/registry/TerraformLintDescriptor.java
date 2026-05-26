package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.TerraformLintParser;

/**
 * A descriptor for Terraform Lint (tflint) JSON reports.
 *
 * @author Akash Manna
 */
class TerraformLintDescriptor extends ParserDescriptor {

    private static final String ID = "tflint";

    private static final String NAME = "Terraform Lint";

    TerraformLintDescriptor() {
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
