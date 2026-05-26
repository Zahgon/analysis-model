package edu.hm.hafner.analysis.parser;

import org.json.JSONArray;
import org.json.JSONObject;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import java.io.Serial;

/**
 * A parser for hadolint json output.
 *
 * <p>
 * Possible usage via docker is:
 * </p>
 * {@code
 * <pre>
 *     docker run --rm -i hadolint/hadolint hadolint -f json - < Dockerfile | jq.
 * </pre>}
 *
 * @author Andreas Mandel
 * @see <a href="https://github.com/hadolint/hadolint">hadolint</a>
 */
public class HadoLintParser extends JsonIssueParser {

    @Serial
    private static final long serialVersionUID = 1618503559862246224L;

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Issue convertToIssue(final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Severity toSeverity(final String level) {
        return switch(level) {
            case "info" ->
                Severity.WARNING_NORMAL;
            case "warning" ->
                Severity.WARNING_HIGH;
            case "error" ->
                Severity.ERROR;
            default ->
                Severity.WARNING_LOW;
        };
    }
}
