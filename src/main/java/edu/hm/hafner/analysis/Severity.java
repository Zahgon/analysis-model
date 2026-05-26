package edu.hm.hafner.analysis;

import org.apache.commons.lang3.Strings;
import com.google.errorprone.annotations.Immutable;
import edu.hm.hafner.util.Ensure;
import edu.hm.hafner.util.Generated;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Severity of an issue. The predefined set of severities consists of an error and three warnings with priorities high,
 * normal, or low. Additional severities can be created if this set of severities is not enough. Note that this class
 * does not cache new instances so that there might exist several severity instances with the same name.
 *
 * @author Ullrich Hafner
 */
@Immutable
public class Severity implements Serializable {

    @Serial
    private static final long serialVersionUID = 8921726169259131484L;

    /**
     * An error, e.g. a compile error.
     */
    public static final Severity ERROR = new Severity("ERROR");

    /**
     * A warning with priority high. Mapping of warning priorities is determined by the corresponding tool.
     */
    public static final Severity WARNING_HIGH = new Severity("HIGH");

    /**
     * A warning with priority normal. Mapping of warning priorities is determined by the corresponding tool.
     */
    public static final Severity WARNING_NORMAL = new Severity("NORMAL");

    /**
     * A warning with priority low. Mapping of warning priorities is determined by the corresponding tool.
     */
    public static final Severity WARNING_LOW = new Severity("LOW");

    private static final Set<Severity> ALL_SEVERITIES = Collections.unmodifiableSet(new LinkedHashSet<>(List.of(ERROR, WARNING_HIGH, WARNING_NORMAL, WARNING_LOW)));

    /**
     * Creates a new {@link Severity} with the specified name. If the name is the same as the name of one of the
     * predefined severities, then this existing severity is returned.
     *
     * @param name
     *         the name of the severity
     *
     * @return the severity
     */
    public static Severity valueOf(final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts String severity to one of the predefined severities. If the provided String does not match,
     * then the default severity will be returned.
     *
     * @param severity
     *         priority as a String
     * @param defaultValue
     *         default severity, if the specified String is {@code null} or is not a valid {@link Severity} name
     *
     * @return enumeration value
     */
    public static Severity valueOf(@CheckForNull final String severity, final Severity defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a String severity to one of the predefined severities. If the provided String does not match (even
     * partly), then the default severity will be returned.
     *
     * @param severity
     *         the severity string
     *
     * @return mapped level.
     */
    public static Severity guessFromString(@CheckForNull final String severity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the severities starting from the specified severity to {@link Severity#ERROR}.
     *
     * @param minimumSeverity
     *         the minimum priority
     *
     * @return the priorities starting from the specified priority
     */
    public static Collection<Severity> collectSeveritiesFrom(final Severity minimumSeverity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the set of predefined {@link Severity} instances.
     *
     * @return all predefined severities
     */
    public static Set<Severity> getPredefinedValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String name;

    /**
     * Creates a new {@link Severity} with the specified name.
     *
     * @param name
     *         the name of the severity
     */
    public Severity(final String name) {
        Ensure.that(name).isNotBlank();
        this.name = name;
    }

    /**
     * Returns the name of the severity.
     *
     * @return the name of the severity
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this instance has a name that is equal to the specified name.
     *
     * @param severityName
     *         the name to check
     *
     * @return {@code true} if this instance has the same name, {@code false} otherwise
     */
    public boolean equalsIgnoreCase(final String severityName) {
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
