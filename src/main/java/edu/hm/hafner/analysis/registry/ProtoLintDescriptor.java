package edu.hm.hafner.analysis.registry;

import java.util.Collection;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.ProtoLintJsonParser;
import edu.hm.hafner.analysis.parser.ProtoLintParser;
import static j2html.TagCreator.*;

/**
 * A descriptor for ProtoLint.
 *
 * <p>We use a composite parser for supporting JSON (preferred) and plaintext (fallback) format.
 *
 * @author Lorenz Munsch
 * @author github@profhenry.de
 */
class ProtoLintDescriptor extends CompositeParserDescriptor {

    private static final String ID = "protolint";

    private static final String NAME = "ProtoLint";

    ProtoLintDescriptor() {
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
}
