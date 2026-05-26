package edu.hm.hafner.analysis.parser;

import java.io.Serial;
import org.json.JSONObject;

/**
 * Class which parses SonarQube reports taken from SonarQube differential scan report (preview).
 *
 * @author Carles Capdevila
 */
public class SonarQubeDiffParser extends SonarQubeParser {

    @Serial
    private static final long serialVersionUID = -47634856667313368L;

    private static final String ISSUE_IS_NEW = "isNew";

    private static final String COMPONENT_MODULE_KEY = "moduleKey";

    private static final String ISSUE_START_LINE = "startLine";

    private static final String ISSUE_END_LINE = "endLine";

    @Override
    boolean accepts(final JSONObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean filterIssue(final JSONObject issue) {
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
