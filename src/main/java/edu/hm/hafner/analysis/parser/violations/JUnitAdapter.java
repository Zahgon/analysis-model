package edu.hm.hafner.analysis.parser.violations;

import java.io.Serial;
import java.util.stream.Stream;
import edu.hm.hafner.analysis.ParsingCanceledException;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import se.bjurr.violations.lib.parsers.JUnitParser;

/**
 * Parses JUnit files.
 *
 * @author Gyanesha Prajjwal
 */
public class JUnitAdapter extends AbstractViolationAdapter {

    @Serial
    private static final long serialVersionUID = -1595503635554896281L;

    /**
     * Report property key to obtain the total number of tests.
     */
    public static final String TOTAL_TESTS = "totalTests";

    /**
     * Report property key to obtain the number of passed tests.
     */
    public static final String PASSED_TESTS = "passedTests";

    /**
     * Report property key to obtain the number of failed tests.
     */
    public static final String FAILED_TESTS = "failedTests";

    /**
     * Report property key to obtain the number of skipped tests.
     */
    public static final String SKIPPED_TESTS = "skippedTests";

    @Override
    JUnitParser createParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Report parseReport(final ReaderFactory readerFactory) throws ParsingCanceledException, ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int count(final ReaderFactory readerFactory, final String text) {
        try (Stream<String> lines = readerFactory.readStream()) {
            return Math.toIntExact(lines.filter(line -> line.contains(text)).count());
        }
    }
}
