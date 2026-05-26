package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.CheckStyleParser;
import edu.hm.hafner.analysis.parser.StyleLintParser;
import java.util.Collection;
import java.util.List;

/**
 * A descriptor for Stylelint. Supports json format {@link StyleLintParser} and for backward compatibility checkstyle {@link CheckStyleParser}.
 *
 * @author Alexander Brandes
 */
class StyleLintDescriptor extends CompositeParserDescriptor {

    private static final String ID = "stylelint";

    private static final String NAME = "Stylelint";

    StyleLintDescriptor() {
        super(ID, NAME);
    }

    @Override
    protected Collection<? extends IssueParser> createParsers() {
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
