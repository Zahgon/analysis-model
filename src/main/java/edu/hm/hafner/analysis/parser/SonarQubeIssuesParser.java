package edu.hm.hafner.analysis.parser;

import java.io.Serial;
import org.json.JSONObject;

/**
 * Class which parses SonarQube reports taken from the SonarQube API (api/issues/search).
 *
 * @author Carles Capdevila
 */
public class SonarQubeIssuesParser extends SonarQubeParser {

    @Serial
    private static final long serialVersionUID = -8213765181968340929L;

    private static final String ISSUE_SUB_PROJECT = "subProject";

    private static final String ISSUE_TEXT_RANGE = "textRange";

    private static final String ISSUE_TEXT_RANGE_START_LINE = "startLine";

    private static final String ISSUE_TEXT_RANGE_END_LINE = "endLine";

    private static final String ISSUE_LINE = "line";

    @Override
    boolean accepts(final JSONObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    String getModulePath(final JSONObject component, final JSONObject issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    int parseStart(final JSONObject issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    int parseEnd(final JSONObject issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
