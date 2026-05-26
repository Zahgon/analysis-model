package edu.hm.hafner.analysis;

import org.apache.commons.lang3.StringUtils;
import edu.hm.hafner.util.Generated;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Links all affected files of a duplicated code fragment. A code duplication could be reported by a code duplication
 * detector like CPD, DupFinder, or Simian.
 */
public final class DuplicationGroup implements Serializable {

    @Serial
    private static final long // release 14.0.0
    serialVersionUID = 14L;

    @SuppressWarnings("serial")
    private final List<Issue> occurrences = new ArrayList<>();

    private String codeFragment = StringUtils.EMPTY;

    /**
     * Creates a new duplication group for the specified code fragment.
     *
     * @param codeFragment
     *         the copied code fragment
     */
    public DuplicationGroup(@CheckForNull final String codeFragment) {
        setCodeFragment(codeFragment);
    }

    /**
     * Creates a new duplication group. The code fragment is not set and should be set using {@link #add(Issue)}.
     */
    public DuplicationGroup() {
        this(StringUtils.EMPTY);
    }

    /**
     * Sets the code fragment of the duplication group. Once this value has been set to a non-empty value it will not
     * change again.
     *
     * @param codeFragment
     *         the copied code fragment
     */
    @SuppressWarnings("InstanceVariableUsedBeforeInitialized")
    public void setCodeFragment(@CheckForNull final String codeFragment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds the specified duplication (represented by an {@link Issue} instance) to this group of duplications.
     *
     * @param issue
     *         the issues that reference the position of the duplicated code fragment
     */
    public void add(final Issue issue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the code fragment that has been duplicated by all members of this group.
     *
     * @return the duplicated code fragment
     */
    public String getCodeFragment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Issue> getDuplications() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Generated
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
