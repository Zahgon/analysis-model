package edu.hm.hafner.analysis.parser;

import java.io.Serial;
import java.util.Optional;
import java.util.regex.Matcher;
import org.apache.commons.lang3.StringUtils;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.LookaheadParser;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.util.LookaheadStream;
import static edu.hm.hafner.analysis.util.IntegerParser.*;

/**
 * A parser for Cadence Incisive Enterprise Simulator.
 *
 * @author Andrew 'Necromant' Andrianov
 */
public class CadenceIncisiveParser extends LookaheadParser {

    @Serial
    private static final long serialVersionUID = -3251791089328958452L;

    private static final String CADENCE_MESSAGE_PATTERN = "(" + "(^[a-zA-Z]+): \\*([a-zA-Z]),([a-zA-Z]+): (.*) " + //ncelab vhdl warning
    "\\[File:(.*), Line:(.*)\\]." + ")|(" + //Warning/error with filename
    "(^[a-zA-Z]+): \\*([a-zA-Z]),([a-zA-Z]+) \\((.*),([0-9]+)\\|([0-9]+)\\): (.*)$" + ")|(" + // make: entering directory
    "(^g?make\\[.*\\]: Entering directory)\\s*(['`]((.*))\\')" + ")|(" + //Single generic warning
    "(^[a-zA-Z]+): \\*([a-zA-Z]),([a-zA-Z]+): (.*)$" + ")";

    /**
     * Creates a new instance of {@link CadenceIncisiveParser}.
     */
    public CadenceIncisiveParser() {
        super(CADENCE_MESSAGE_PATTERN);
    }

    @Override
    protected Optional<Issue> createIssue(final Matcher matcher, final LookaheadStream lookahead, final IssueBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
