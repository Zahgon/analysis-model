package edu.hm.hafner.analysis.parser.violations;

import java.io.Serial;
import se.bjurr.violations.lib.parsers.PyDocStyleParser;

/**
 * Parses PyDocStyle results files.
 *
 * @author Ullrich Hafner
 */
public class PyDocStyleAdapter extends AbstractViolationAdapter {

    @Serial
    private static final long serialVersionUID = 1119003057153007718L;

    @Override
    PyDocStyleParser createParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
