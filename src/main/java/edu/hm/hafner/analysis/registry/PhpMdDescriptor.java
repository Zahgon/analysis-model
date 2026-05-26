package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Report.IssueType;
import edu.hm.hafner.analysis.parser.PhpMdParser;

/**
 * A descriptor for PHP Mess Detector (PHPMD).
 *
 * @author Akash Manna
 */
class PhpMdDescriptor extends ParserDescriptor {

    private static final String ID = "php-md";

    private static final String NAME = "PHP Mess Detector";

    PhpMdDescriptor() {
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
    public String getIconUrl() {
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
}
