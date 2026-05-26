package edu.hm.hafner.analysis.parser;

import org.apache.commons.lang3.Strings;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.LookaheadParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.util.LookaheadStream;
import java.io.Serial;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static j2html.TagCreator.*;

/**
 * A parser for ErrorProne warnings during a Maven build.
 *
 * @author Ullrich Hafner
 */
public class ErrorProneParser extends LookaheadParser {

    @Serial
    private static final long serialVersionUID = 8434408068719510740L;

    private static final Pattern URL_PATTERN = Pattern.compile("\\s+\\(see (?<url>http\\S+)\\s*\\)");

    private static final Pattern FIX_PATTERN = Pattern.compile("\\s+Did you mean '(?<code>.*)'\\?");

    private static final String WARNINGS_PATTERN = "^(?:\\[\\p{Alnum}*\\]\\s+)?" + "\\[(?<severity>WARNING|ERROR)\\]\\s+" + "(?<file>.+):" + "\\[(?<line>\\d+)(?:,(?<column>\\d+))?\\]\\s+" + "\\[(?<type>\\w+)\\]\\s+" + "(?<message>.*)";

    private static final String SEE_ERROR_PRONE_DOCUMENTATION = "See ErrorProne documentation.";

    /**
     * Creates a new instance of {@link ErrorProneParser}.
     */
    public ErrorProneParser() {
        super(WARNINGS_PATTERN);
    }

    @Override
    protected Optional<Issue> createIssue(final Matcher matcher, final LookaheadStream lookahead, final IssueBuilder builder) throws ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String appendPeriod(final Matcher matcher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the description of a warning.
     *
     * @param lookahead
     *         the input stream
     *
     * @return the description
     */
    static String createDescription(final LookaheadStream lookahead) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
