package edu.hm.hafner.analysis;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.xml.sax.SAXException;
import edu.hm.hafner.analysis.ModuleDetectorRunner.FileSystemFacade;

/**
 * Detects module names by parsing the name of a source file, the ANT build.xml.
 */
class AntModuleDetector extends AbstractModuleDetector {

    static final String ANT_PROJECT = "build.xml";

    AntModuleDetector(final FileSystemFacade fileSystemFacade) {
        super(fileSystemFacade);
    }

    @Override
    String getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    void collectProjects(final Map<String, String> mapping, final List<String> projects) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the project name stored in the Ant build.xml.
     *
     * @param buildXml
     *         Ant build.xml file name
     *
     * @return the project name or an empty string if the name could not be resolved
     */
    private String parseBuildXml(final String buildXml) {
        try (var file = getFactory().open(buildXml)) {
            var digester = new SecureDigester(ModuleDetectorRunner.class);
            digester.push(new StringBuilder());
            var xPath = "project";
            digester.addCallMethod(xPath, "append", 1);
            digester.addCallParam(xPath, 0, "name");
            var result = digester.parse(file);
            return result.toString();
        } catch (IOException | SAXException | InvalidPathException ignored) {
            // ignore
        }
        return StringUtils.EMPTY;
    }
}
