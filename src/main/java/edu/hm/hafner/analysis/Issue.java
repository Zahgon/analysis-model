package edu.hm.hafner.analysis;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import edu.hm.hafner.util.Ensure;
import edu.hm.hafner.util.LineRange;
import edu.hm.hafner.util.LineRangeList;
import edu.hm.hafner.util.PathUtil;
import edu.hm.hafner.util.TreeString;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.Serial;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * An issue reported by a static analysis tool. Use the provided {@link IssueBuilder builder} to create new instances.
 *
 * @author Ullrich Hafner
 */
@SuppressWarnings({ "PMD.GodClass", "PMD.CyclomaticComplexity", "PMD.ExcessivePublicCount", "PMD.TooManyFields", "NoFunctionalReturnType" })
public class Issue implements Serializable {

    @Serial
    private static final long // release 14.0.0
    serialVersionUID = 14L;

    private static final PathUtil PATH_UTIL = new PathUtil();

    static final String UNDEFINED = "-";

    /**
     * Returns the value of the property with the specified name for a given issue instance.
     *
     * @param issue
     *         the issue to get the property for
     * @param propertyName
     *         the name of the property
     *
     * @return the function that obtains the value
     */
    public static String getPropertyValueAsString(final Issue issue, final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a function that can dynamically obtain the value of the property with the specified name of an issue
     * instance.
     *
     * @param propertyName
     *         the name of the property
     *
     * @return the function that obtains the value
     */
    public static Function<Issue, String> getPropertyValueGetter(final String propertyName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the package name of an issue is equal to the specified package name.
     *
     * @param packageName
     *         the package name to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byPackageName(final String packageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the module name of an issue is equal to the specified module name.
     *
     * @param moduleName
     *         the module name to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byModuleName(final String moduleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the file name of an issue is equal to the specified file name.
     *
     * @param fileName
     *         the file name to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byFileName(final String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the folder of an issue is equal to the specified folder.
     *
     * @param folder
     *         the folder to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byFolder(final String folder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the severity of an issue is equal to the specified severity.
     *
     * @param severity
     *         the severity to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> bySeverity(final Severity severity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the category of an issue is equal to the specified category.
     *
     * @param category
     *         the category to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byCategory(final String category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the origin of an issue is equal to the specified origin.
     *
     * @param origin
     *         the origin to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byOrigin(final String origin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a predicate that checks if the type of issue is equal to the specified type.
     *
     * @param type
     *         the type to match
     *
     * @return the predicate
     */
    public static Predicate<Issue> byType(final String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // almost final
    private String category;

    // almost final
    private String type;

    private final Severity severity;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private int // replaced by locations since 14.0.0
    lineStart = -1;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private int // replaced by locations since 14.0.0
    lineEnd = -1;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private int // replaced by locations since 14.0.0
    columnStart = -1;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private int // replaced by locations since 14.0.0
    columnEnd = -1;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @CheckForNull
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private TreeString // replaced by locations since 14.0.0
    fileName = null;

    // used in readResolve()
    @Deprecated
    // used in readResolve()
    @CheckForNull
    // used in readResolve()
    @SuppressWarnings("DeprecatedIsStillUsed")
    private LineRangeList // replaced by locations since 14.0.0
    lineRanges = null;

    @SuppressWarnings("serial")
    private List<Location> // fixed
    locations;

    // fixed
    private final UUID id;

    @CheckForNull
    private final Serializable // fixed
    additionalProperties;

    // mutable, not part of equals
    private String reference;

    // mutable
    private String origin;

    // mutable
    private String originName;

    // mutable
    private String moduleName;

    // mutable
    private TreeString packageName;

    // mutable, not part of equals, @since 8.0.0
    private String pathName;

    // fixed
    private final TreeString message;

    // fixed
    private String description;

    // mutable, not part of equals
    private String fingerprint;

    // mutable, not part of equals
    private boolean partOfModifiedCode;

    /**
     * Creates a new instance of {@link Issue} using the specified properties.
     *
     * @param pathName
     *         the path that contains the affected file
     * @param locations
     *         the locations related to this issue, the first location is the primary location
     *         that contains file name, line, and column information
     * @param category
     *         the category of this issue (depends on the available categories of the static analysis tool)
     * @param type
     *         the type of this issue (depends on the available types of the static analysis tool)
     * @param packageName
     *         the name of the package (or name space) that contains this issue
     * @param moduleName
     *         the name of the moduleName (or project) that contains this issue
     * @param severity
     *         the severity of this issue
     * @param message
     *         the detail message of this issue
     * @param description
     *         the description for this issue
     * @param origin
     *         the ID of the tool that did report this issue
     * @param originName
     *         the name of the tool that did report this issue
     * @param reference
     *         an arbitrary reference to the execution of the static analysis tool (build ID, timestamp, etc.)
     * @param fingerprint
     *         the fingerprint for this issue
     * @param additionalProperties
     *         additional properties from the statical analysis tool
     * @param id
     *         the ID of this issue
     */
    @SuppressWarnings("ParameterNumber")
    Issue(@CheckForNull final String pathName, final List<Location> locations, final String category, final String type, final TreeString packageName, final String moduleName, final Severity severity, final TreeString message, final String description, final String origin, final String originName, final String reference, final String fingerprint, @CheckForNull final Serializable additionalProperties, final UUID id) {
        this.pathName = normalizeFileName(pathName);
        this.locations = new ArrayList<>(locations);
        this.category = category;
        this.type = type;
        this.packageName = packageName;
        this.moduleName = moduleName;
        this.severity = severity;
        this.message = message;
        this.description = description;
        this.origin = origin;
        this.originName = originName;
        this.reference = reference;
        this.fingerprint = fingerprint;
        this.additionalProperties = additionalProperties;
        this.id = id;
    }

    /**
     * Called after deserialization to improve the memory usage and to restore new fields with default values.
     *
     * @return this
     */
    @Serial
    @SuppressFBWarnings(value = "RCN_REDUNDANT_NULLCHECK_OF_NONNULL_VALUE", justification = "Deserialization of instances that do not have all fields yet")
    // we need to assign null to deprecated fields to clear them
    @SuppressWarnings("PMD.NullAssignment")
    protected Object readResolve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String normalizeFileName(@CheckForNull final String platformFileName) {
        if (platformFileName == null || UNDEFINED.equals(platformFileName) || StringUtils.isBlank(platformFileName)) {
            return UNDEFINED;
        }
        return PATH_UTIL.getAbsolutePath(platformFileName);
    }

    /**
     * Returns the unique ID of this issue.
     *
     * @return the unique ID
     */
    public UUID getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the affected file. This file name is a path relative to the path of the affected files
     * (returned by {@link #getPath()}).
     *
     * @return the name of the file that contains this issue
     * @see #getPath()
     */
    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the tree-string containing the name of the affected file. This file name is a path relative to the path
     * of the affected files (returned by {@link #getPath()}).
     *
     * @return the cached tree-string containing the name of the file that contains this issue
     */
    TreeString getFileNameTreeString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the folder that contains the affected file of this issue. Note that this path is not an absolute path, it
     * is relative to the path of the affected files (returned by {@link #getPath()}).
     *
     * @return the folder of the file that contains this issue
     */
    public String getFolder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the base name of the file that contains this issue (i.e., the file name without the full path).
     *
     * @return the base name of the file that contains this issue
     */
    public String getBaseName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the absolute path of the affected file.
     *
     * @return the base name of the file that contains this issue
     */
    public String getAbsolutePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the path of the affected file. Note that this path is not the parent folder of the affected file. This
     * path is the folder that contains all the affected files of a {@link Report}. If this path is not defined, then
     * the default value {@link #UNDEFINED} is returned.
     *
     * @return the base name of the file that contains this issue
     */
    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name of the file that contains this issue.
     *
     * @param pathName
     *         the path that contains the affected file
     * @param fileName
     *         the file name to set
     */
    @SuppressWarnings("checkstyle:HiddenField")
    void setFileName(final String pathName, final TreeString fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Location createLocation(final Location existing, final TreeString oldFileName, final TreeString newFileName) {
        if (existing.getFileNameTreeString().equals(oldFileName)) {
            return new Location(newFileName, existing.getLineStart(), existing.getLineEnd(), existing.getColumnStart(), existing.getColumnEnd());
        }
        return existing;
    }

    /**
     * Returns whether this issue has a file name set.
     *
     * @return {@code true} if this issue has a file name set
     * @see #getFileName()
     */
    public boolean hasFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the category of this issue (depends on the available categories of the static analysis tool). Examples
     * for categories are "Deprecation", "Design", or "Javadoc".
     *
     * @return the category
     */
    public String getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the type of this issue (depends on the available types of the static analysis tool). The type typically
     * is the associated rule of the static analysis tool that reported this issue.
     *
     * @return the type
     */
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the severity of this issue.
     *
     * @return the severity
     */
    public Severity getSeverity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the detailed message for this issue.
     *
     * @return the message
     */
    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    TreeString getInternalMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an additional description for this issue. Static analysis tools might provide some additional information
     * about this issue. This description may contain valid HTML.
     *
     * @return the description
     */
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the first line of this issue (lines start at 1; 0 indicates the whole file).
     *
     * @return the first line
     */
    public int getLineStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the last line of this issue (lines start at 1).
     *
     * @return the last line
     */
    public int getLineEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns additional line ranges for this issue. Not that the primary range given by {@code lineStart} and {@code
     * lineEnd} is not included.
     *
     * @return the last line
     * @deprecated use {@link #getLocations()} instead
     */
    @Deprecated
    // it is used in generated assertions only
    @SuppressWarnings("DeprecatedIsStillUsed")
    public Iterable<? extends LineRange> getLineRanges() {
        return locations.stream().skip(// primary location is not included
        1).map(location -> new LineRange(location.getLineStart(), location.getLineEnd())).toList();
    }

    /**
     * Returns all locations of this issue. The first location is the primary location.
     * Some warnings span multiple files, such as GNU CC's reorder warning for C++ where
     * the warning shows up in the initializer list but references the header file.
     *
     * @return the locations
     */
    public List<Location> getLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the primary (first) location of this issue.
     *
     * @return the primary location
     */
    public Location getPrimaryLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this issue has additional file locations beyond the primary one.
     *
     * @return {@code true} if this issue has additional file locations, {@code false} otherwise
     */
    public boolean hasSecondaryLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all secondary locations of this issue. The first location is the primary location.
     *
     * @return an unmodifiable list of all locations
     */
    public List<Location> getSecondaryLocations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether the locations of this issue contain the specified line.
     * If this issue has no lines defined, then this method will return {@code true}.
     *
     * @param line
     *         the line to check
     *
     * @return {@code true} if the specified line is within the line ranges of this issue, {@code false} otherwise
     */
    @SuppressWarnings("PMD.SimplifyBooleanReturns")
    public boolean affectsLine(final int line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the first column of this issue (columns start at 1, 0 indicates the whole line).
     *
     * @return the first column
     */
    public int getColumnStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the last column of this issue (columns start at 1).
     *
     * @return the last column
     */
    public int getColumnEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the package or name space (or similar concept) that contains this issue.
     *
     * @return the package name
     */
    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the tree-string containing the name of the package or name space (or similar concept) that contains this
     * issue.
     *
     * @return the package name
     */
    TreeString getInternalPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name of the package or name space (or similar concept) that contains this issue.
     *
     * @param packageName
     *         the name of the package
     */
    void setPackageName(final TreeString packageName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this issue has a package name set.
     *
     * @return {@code true} if this issue has a package name set
     * @see #getPackageName()
     */
    public boolean hasPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the module or project (or similar concept) that contains this issue.
     *
     * @return the module
     */
    public String getModuleName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name of the module or project (or similar concept) that contains this issue.
     *
     * @param moduleName
     *         the module name to set
     */
    void setModuleName(@CheckForNull final String moduleName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this issue has a module name set.
     *
     * @return {@code true} if this issue has a module name set
     * @see #getModuleName()
     */
    public boolean hasModuleName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the ID of the tool that did report this issue.
     *
     * @return the ID of the origin
     */
    public String getOrigin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean hasOrigin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the name of the tool that did report this issue.
     *
     * @return the name of the origin
     */
    public String getOriginName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the ID of the tool that did report this issue.
     *
     * @param origin
     *         the origin
     */
    void setOrigin(final String origin) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the ID and the name of the tool that did report this issue.
     *
     * @param originId
     *         the ID of the origin
     * @param name
     *         the name of the origin
     */
    void setOrigin(final String originId, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a reference to the execution of the static analysis tool (build ID, timestamp, etc.).
     *
     * @return the reference
     */
    public String getReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a reference to the execution of the static analysis tool (build ID, timestamp, etc.). This property should
     * not be set by parsers as it is overwritten by the {@link IssueDifference differencing engine} while computing new
     * and fixed issues.
     *
     * @param reference
     *         the reference
     */
    void setReference(@CheckForNull final String reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the fingerprint for this issue. Used to decide if two issues are equal even if the equals method returns
     * {@code false} since some properties differ due to code refactorings. The fingerprint is created by
     * analyzing the content of the affected file.
     *
     * <p>
     * Note: the fingerprint is not part of the equals method since the fingerprint might change due to an unrelated
     * refactoring of the source code.
     * </p>
     *
     * @return the fingerprint of this issue
     */
    public String getFingerprint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the fingerprint for this issue to the given value.
     *
     * @param fingerprint
     *         the fingerprint to set
     *
     * @see #getFingerprint()
     */
    void setFingerprint(@CheckForNull final String fingerprint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this issue already has a fingerprint set.
     *
     * @return {@code true} if this issue already has a fingerprint set
     */
    public boolean hasFingerprint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether this issue affects a code line that has been modified recently.
     *
     * @return {@code true} if this issue affects a code line that has been modified recently.
     * @see IssuesInModifiedCodeMarker
     */
    public boolean isPartOfModifiedCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Marks the issue as part of a source control diff.
     */
    void markAsPartOfModifiedCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns additional properties for this issue. A static analysis tool may store additional properties in this
     * untyped object. This object will be serialized and is used in {@code equals} and {@code hashCode}.
     *
     * @return the additional properties
     */
    @CheckForNull
    public Serializable getAdditionalProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Strips whitespace from the start and end of a String returning an empty String if {@code null} input.
     *
     * @param string
     *         the string to check
     *
     * @return the stripped string or the empty string if the specified string is {@code null}
     */
    private String stripToEmpty(@CheckForNull final String string) {
        return StringUtils.stripToEmpty(string).intern();
    }

    @SuppressWarnings("all")
    @Override
    public boolean equals(@CheckForNull final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
