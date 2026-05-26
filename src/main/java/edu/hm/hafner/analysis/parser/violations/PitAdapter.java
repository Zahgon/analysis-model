package edu.hm.hafner.analysis.parser.violations;

import org.apache.commons.lang3.Strings;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import java.io.Serial;
import java.util.Map;
import java.util.Set;
import se.bjurr.violations.lib.model.SEVERITY;
import se.bjurr.violations.lib.model.Violation;
import se.bjurr.violations.lib.parsers.PiTestParser;

/**
 * Parses PIT results files.
 *
 * @author Ullrich Hafner
 */
public class PitAdapter extends AbstractViolationAdapter {

    @Serial
    private static final long serialVersionUID = -7811207963029906228L;

    private static final String STATUS = "status";

    private static final String SURVIVED = "SURVIVED";

    private static final String NO_COVERAGE = "NO_COVERAGE";

    private static final String KILLED = "KILLED";

    private static final String MUTATORS_PACKAGE = "org.pitest.mutationtest.engine.gregor.mutators.";

    /**
     * Report property key to obtain the total number of mutations.
     */
    public static final String TOTAL_MUTATIONS = "totalMutations";

    /**
     * Report property key to obtain the number of killed mutations.
     */
    public static final String KILLED_MUTATIONS = "killedMutations";

    /**
     * Report property key to obtain the number of killed mutations.
     */
    public static final String UNCOVERED_MUTATIONS = "uncoveredMutations";

    /**
     * Report property key to obtain the number of killed mutations.
     */
    public static final String SURVIVED_MUTATIONS = "survivedMutations";

    @Override
    PiTestParser createParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    boolean isValid(final Violation violation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    Severity convertSeverity(final SEVERITY severity, final Violation violation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void postProcess(final Report report, final Set<Violation> violations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void extractAdditionalProperties(final IssueBuilder builder, final Violation violation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getMutationStatus(final Violation violation) {
        return violation.getSpecifics().getOrDefault(STATUS, KILLED);
    }
}
