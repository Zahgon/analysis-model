package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.QtTranslationParser;

/**
 * A descriptor for translation files of Qt.
 *
 * @author Lorenz Munsch
 */
class QtTranslationDescriptor extends ParserDescriptor {

    private static final String ID = "qt-translation";

    private static final String NAME = "Qt translations";

    QtTranslationDescriptor() {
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
}
