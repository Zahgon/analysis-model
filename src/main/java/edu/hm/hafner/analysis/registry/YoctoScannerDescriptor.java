package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.YoctoScannerParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for Yocto Scanner.
 *
 * @author Michael Trimarchi
 */
class YoctoScannerDescriptor extends ParserDescriptor {

    private static final String ID = "yoctocli";

    private static final String NAME = "Yocto Scanner";

    YoctoScannerDescriptor() {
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
