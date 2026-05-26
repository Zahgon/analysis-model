package edu.hm.hafner.analysis.parser;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.ReaderFactory;
import edu.hm.hafner.analysis.Report;
import java.io.IOException;
import java.io.Serial;
import java.util.Optional;
import java.util.stream.StreamSupport;

/**
 * Parser that reads the 1:1 JSON mapping of the properties of the {@link Issue} bean.
 *
 * @author Jeremie Bresson
 */
public class JsonParser extends JsonBaseParser {

    @Serial
    private static final long serialVersionUID = -6494117943149352139L;

    private static final String ISSUES = "issues";

    private static final boolean SEQUENTIAL = false;

    @Override
    public boolean accepts(final ReaderFactory readerFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Report parseReport(final ReaderFactory readerFactory) throws ParsingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
