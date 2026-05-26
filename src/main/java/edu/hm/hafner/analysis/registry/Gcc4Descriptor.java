package edu.hm.hafner.analysis.registry;

import java.util.Collection;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.Gcc4Cc1Parser;
import edu.hm.hafner.analysis.parser.Gcc4CompilerParser;
import edu.hm.hafner.analysis.parser.Gcc4LinkerParser;

/**
 * A descriptor for the GNU C Compiler (gcc).
 *
 * <p>
 * Supports GCC version 4 and newer, including modern versions up to GCC 15+.
 * This parser handles the standard GCC output format introduced in GCC 4.
 * </p>
 *
 * <p>
 * For legacy GCC versions (pre-GCC 4), use the "gcc3" parser instead.
 * </p>
 *
 * @author Lorenz Munsch
 */
class Gcc4Descriptor extends CompositeParserDescriptor {

    private static final String ID = "gcc";

    private static final String NAME = "GNU C Compiler (GCC)";

    Gcc4Descriptor() {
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
