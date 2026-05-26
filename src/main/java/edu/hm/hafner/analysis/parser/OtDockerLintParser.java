package edu.hm.hafner.analysis.parser;

import org.json.JSONArray;
import org.json.JSONObject;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import java.io.Serial;

/**
 * A parser for ot-docker-linter json output.
 *
 * @author Abhishek Dubey
 * @see <a href="https://github.com/opstree/OT-Dockerlinter">ot-docker-linter</a>
 */
public class OtDockerLintParser extends JsonIssueParser {

    @Serial
    private static final long serialVersionUID = 1316973497861475787L;

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonIssue, final IssueBuilder issueBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
