package edu.hm.hafner.analysis.parser;

import org.json.JSONObject;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Severity;
import java.io.Serial;
import java.util.Optional;

/**
 * Parser report in JSON format as exported by DScanner.
 *
 * @author Andre Pany
 */
public class DScannerParser extends JsonParser {

    @Serial
    private static final long serialVersionUID = -3396574381502866972L;

    private static final String KEY = "key";

    private static final String LINE = "line";

    private static final String COLUMN = "column";

    @Override
    Optional<Issue> convertToIssue(final JSONObject jsonIssue, final IssueBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Severity getSeverityByKey(final String key) {
        var parts = key.split("\\.", -1);
        return switch(parts[1]) {
            case "suspicious", "deprecated" ->
                Severity.WARNING_NORMAL;
            case "bugs" ->
                Severity.WARNING_HIGH;
            default ->
                Severity.WARNING_LOW;
        };
    }
}
