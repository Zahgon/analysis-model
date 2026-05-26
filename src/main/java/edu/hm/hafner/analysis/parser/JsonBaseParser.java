package edu.hm.hafner.analysis.parser;

import org.json.JSONArray;
import org.json.JSONObject;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.Location;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.util.TreeStringBuilder;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Base Parser JSON format.
 *
 * @author Jeremie Bresson
 */
abstract class JsonBaseParser extends IssueParser {

    @Serial
    private static final long serialVersionUID = -2318844382394973833L;

    private static final TreeStringBuilder TREE_STRING_BUILDER = new TreeStringBuilder();

    /**
     * Deserialize an Issue from a JSON object.
     *
     * @param jsonIssue
     *         the issue as a JSON object
     *
     * @return issue instance
     */
    Optional<Issue> convertToIssue(final JSONObject jsonIssue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Deserialize an Issue from a JSON object. Properties that are not part of equals like {@code reference} or
     * {@code directory} will be skipped.
     *
     * @param jsonIssue
     *         the issue as a JSON object
     * @param builder
     *         the issue builder to use
     *
     * @return issue instance
     */
    @SuppressWarnings({ "PMD.CyclomaticComplexity", "PMD.CognitiveComplexity", "PMD.NPathComplexity" })
    Optional<Issue> convertToIssue(final JSONObject jsonIssue, final IssueBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void convertToLineRangeList(final JSONArray jsonRanges, final IssueBuilder builder) {
        for (int i = 0; i < jsonRanges.length(); i++) {
            var jsonRange = jsonRanges.getJSONObject(i);
            if (jsonRange.has(LINE_RANGE_START)) {
                var lineStart = jsonRange.getInt(LINE_RANGE_START);
                if (jsonRange.has(LINE_RANGE_END)) {
                    builder.addLocation(lineStart, jsonRange.getInt(LINE_RANGE_END));
                } else {
                    builder.addLocation(lineStart, lineStart);
                }
            } else if (jsonRange.has(LINE_RANGE_END)) {
                var line = jsonRange.getInt(LINE_RANGE_END);
                builder.addLocation(line, line);
            }
        }
    }

    private List<Location> convertToLocationList(final JSONArray jsonLocations) {
        var locations = new ArrayList<Location>();
        for (int i = 0; i < jsonLocations.length(); i++) {
            var jsonLocation = jsonLocations.getJSONObject(i);
            var fileName = TREE_STRING_BUILDER.intern(jsonLocation.optString(FILE_LOCATION_FILE_NAME, "-"));
            var lineStart = jsonLocation.optInt(FILE_LOCATION_LINE_START, 0);
            var lineEnd = jsonLocation.optInt(FILE_LOCATION_LINE_END, lineStart);
            var columnStart = jsonLocation.optInt(FILE_LOCATION_COLUMN_START, 0);
            var columnEnd = jsonLocation.optInt(FILE_LOCATION_COLUMN_END, columnStart);
            locations.add(new Location(fileName, lineStart, lineEnd, columnStart, columnEnd));
        }
        return locations;
    }
}
