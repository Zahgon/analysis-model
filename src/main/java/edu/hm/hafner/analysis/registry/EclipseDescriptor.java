package edu.hm.hafner.analysis.registry;

import java.util.Collection;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.EclipseMavenParser;
import edu.hm.hafner.analysis.parser.EclipseParser;
import edu.hm.hafner.analysis.parser.EclipseXmlParser;

/**
 * A descriptor for the Eclipse compiler (text format).
 *
 * @author Lorenz Munsch
 */
class EclipseDescriptor extends CompositeParserDescriptor {

    private static final String ID = "eclipse";

    private static final String NAME = "Eclipse ECJ";

    EclipseDescriptor() {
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
}
