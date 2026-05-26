package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.VeraCodePipelineScannerParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for Veracode Pipeline Scanner.
 *
 * @author Juri Duval
 */
class VeraCodePipelineScannerDescriptor extends ParserDescriptor {

    private static final String ID = "veracode-pipeline-scanner";

    private static final String NAME = "Veracode Pipeline Scanner";

    VeraCodePipelineScannerDescriptor() {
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
}
