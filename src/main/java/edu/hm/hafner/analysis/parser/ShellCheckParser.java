package edu.hm.hafner.analysis.parser;

import org.json.JSONArray;
import org.json.JSONObject;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import java.io.Serial;

/**
 * A parser for ShellCheck JSON output.
 *
 * @author Akash Manna
 * @see <a href="https://github.com/koalaman/shellcheck">ShellCheck on GitHub</a>
 */
public class ShellCheckParser extends JsonIssueParser {

    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Issue convertToIssue(final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addFixableMessage(final JSONObject jsonIssue, final IssueBuilder issueBuilder, final String message) {
        if (!jsonIssue.has("fix")) {
            return;
        }
        JSONObject fix = jsonIssue.getJSONObject("fix");
        if (!fix.has("replacements") || fix.isNull("replacements")) {
            return;
        }
        JSONArray replacements = fix.getJSONArray("replacements");
        if (replacements.length() > 0) {
            issueBuilder.setMessage(message + " [fixable]");
        }
    }
}
