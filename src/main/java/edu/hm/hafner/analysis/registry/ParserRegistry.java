package edu.hm.hafner.analysis.registry;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import edu.hm.hafner.analysis.IssueParser;
import j2html.tags.ContainerTag;
import j2html.tags.DomContent;
import static j2html.TagCreator.*;

/**
 * Provides a registry for all available {@link IssueParser parsers}.
 *
 * @author Lorenz Munsch
 */
@SuppressWarnings({ "checkstyle:ClassDataAbstractionCoupling", "checkstyle:ClassFanOutComplexity" })
public class ParserRegistry {

    private static final String BULB_EMOJI = ":bulb:";

    private static final ParserDescriptor[] ALL_DESCRIPTORS = { new AcuCobolDescriptor(), new AjcDescriptor(), new AnchoreCtlDescriptor(), new AndroidLintDescriptor(), new AnsibleLintDescriptor(), new AnsibleLaterDescriptor(), new AquaScannerDescriptor(), new ArmccCompilerDescriptor(), new BanditDescriptor(), new BluePearlDescriptor(), new BrakemanDescriptor(), new BuckminsterDescriptor(), new CadenceIncisiveDescriptor(), new CargoDescriptor(), new CargoClippyDescriptor(), new CargoAuditDescriptor(), new CcmDescriptor(), new CfnLintDescriptor(), new CfnNagDescriptor(), new CheckovDescriptor(), new CheckStyleDescriptor(), new ClairDescriptor(), new ClangAnalyzerDescriptor(), new ClangDescriptor(), new ClangTidyDescriptor(), new CmakeDescriptor(), new CodeAnalysisDescriptor(), new CodeCheckerDescriptor(), new CodeGuruSecurityDescriptor(), new CodeClimateDescriptor(), new CodeGeneratorDescriptor(), new CodeNarcDescriptor(), new CoolfluxChessccDescriptor(), new CoverityDescriptor(), new CpdDescriptor(), new CppCheckDescriptor(), new CppLintDescriptor(), new CrossCoreEmbeddedStudioDescriptor(), new CssLintDescriptor(), new DartAnalyzeDescriptor(), new DetektDescriptor(), new DiabCDescriptor(), new DocFxDescriptor(), new DockerLintDescriptor(), new DoxygenDescriptor(), new DrMemoryDescriptor(), new DScannerDescriptor(), new DupfinderDescriptor(), new EclipseDescriptor(), new EmbeddedEngineerDescriptor(), new ErlcDescriptor(), new ErrorProneDescriptor(), new EsLintDescriptor(), new FindBugsDescriptor(), new Flake8Descriptor(), new FlawfinderDescriptor(), new FlexSdkDescriptor(), new FlowDescriptor(), new FoodCriticDescriptor(), new FxcopDescriptor(), new Gcc4Descriptor(), new GccDescriptor(), new GendarmeDescriptor(), new GhsMultiDescriptor(), new GitGuardianDescriptor(), new GitleaksDescriptor(), new GnatDescriptor(), new GnuFortranDescriptor(), new GolangCiLintDescriptor(), new GosecDescriptor(), new GoLintDescriptor(), new GoVetDescriptor(), new GrypeDescriptor(), new HadoLintDescriptor(), new IarCstatDescriptor(), new IarDescriptor(), new IbLinterDescriptor(), new IdeaInspectionDescriptor(), new InferDescriptor(), new IntelDescriptor(), new InvalidsDescriptor(), new JavaDescriptor(), new JavaDocDescriptor(), new JcreportDescriptor(), new JsHintDescriptor(), new JsLintDescriptor(), new JUnitDescriptor(), new KlocWorkDescriptor(), new KotlinDescriptor(), new KtLintDescriptor(), new KubeHunterDescriptor(), new KubesecDescriptor(), new KubeLinterDescriptor(), new KubeScoreDescriptor(), new KyvernoDescriptor(), new MarkdownLintDescriptor(), new MavenConsoleDescriptor(), new MentorGraphicsDescriptor(), new MetrowerksCodeWarriorDescriptor(), new MsBuildDescriptor(), new MyPyDescriptor(), new NagFortranDescriptor(), new NativeFormatDescriptor(), new NixDescriptor(), new NpmAuditDescriptor(), new OeLintAdvDescriptor(), new OtDockerLintDescriptor(), new OwaspDependencyCheckDescriptor(), new PcLintDescriptor(), new Pep8Descriptor(), new PerforceDescriptor(), new PerlCriticDescriptor(), new PhpCodeSnifferDescriptor(), new PhpDescriptor(), new PhanDescriptor(), new PhpStanDescriptor(), new PhpMdDescriptor(), new PitDescriptor(), new PmdDescriptor(), new PnpmAuditDescriptor(), new PolyspaceDescriptor(), new PreFastDescriptor(), new ProtoLintDescriptor(), new PuppetLintDescriptor(), new PsalmDescriptor(), new PvsStudioDescriptor(), new PyDocStyleDescriptor(), new PyLintDescriptor(), new QacSourceCodeAnalyserDescriptor(), new QtTranslationDescriptor(), new ResharperDescriptor(), new RevApiDescriptor(), new ReviveDescriptor(), new RfLintDescriptor(), new RoboCopyDescriptor(), new RuboCopDescriptor(), new RuffDescriptor(), new SarifDescriptor(), new ScalaDescriptor(), new SemgrepDescriptor(), new ShellCheckDescriptor(), new SimianDescriptor(), new SimulinkCheckDescriptor(), new SnykDescriptor(), new SqlFluffDescriptor(), new StaticcheckDescriptor(), new SonarQubeDescriptor(), new SpectralDescriptor(), new SphinxBuildDescriptor(), new SpotBugsDescriptor(), new StyleCopDescriptor(), new StyleLintDescriptor(), new SunCDescriptor(), new SwiftLintDescriptor(), new TaglistDescriptor(), new TaskingVxCompilerDescriptor(), new TerraformLintDescriptor(), new TfsecDescriptor(), new TiCcsDescriptor(), new TnsdlDescriptor(), new TrivyDescriptor(), new TruffleHogDescriptor(), new TsLintDescriptor(), new ValeDescriptor(), new ValgrindDescriptor(), new VeraCodePipelineScannerDescriptor(), new XlcDescriptor(), new YamlLintDescriptor(), new YoctoScannerDescriptor(), new XmlLintDescriptor(), new YuiCompressorDescriptor(), new ZptLintDescriptor() };

    private final Map<String, ParserDescriptor> descriptors;

    /**
     * Creates a new registry instance.
     */
    public ParserRegistry() {
        descriptors = Arrays.stream(ALL_DESCRIPTORS).collect(Collectors.toMap(ParserDescriptor::getId, Function.identity()));
    }

    /**
     * Returns the IDs of all available parsers.
     *
     * @return a set of all IDs
     */
    public Set<String> getIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the names of all available parsers.
     *
     * @return a set of all names
     */
    public Set<String> getNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns whether a parser with the specified ID exists.
     *
     * @param id
     *         the ID to check
     *
     * @return {@code true} if the parser exists, {@code false} otherwise
     */
    public boolean contains(final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link ParserDescriptor} with the specified ID.
     *
     * @param id
     *         the ID of the parser
     *
     * @return the requested descriptor
     * @throws NoSuchElementException
     *         if no such parser exists
     */
    public ParserDescriptor get(final String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all descriptors.
     *
     * @return all supported descriptors
     */
    public List<ParserDescriptor> getAllDescriptors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Utility to create a report with all available descriptors. The report will be stored in the file
     * "SUPPORTED-FORMATS.md" in the top level directory.
     *
     * @param unused
     *         not used
     *
     * @throws IOException
     *         of the file `SUPPORTED-FORMATS.md` cannot be written locally
     */
    public static void main(final String... unused) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<ContainerTag> getTableRows(final ParserDescriptor descriptor) {
        List<ContainerTag> rows = new ArrayList<>();
        rows.add(tr().with(td(descriptor.getId()), td(getIcon(descriptor)), td(getName(descriptor)), td(StringUtils.defaultIfBlank(descriptor.getPattern(), "-"))));
        if (descriptor.hasHelp()) {
            rows.add(tr().with(td().attr("colspan", "4").with(join(BULB_EMOJI, rawHtml(descriptor.getHelp())))));
        }
        return rows;
    }

    private static DomContent getName(final ParserDescriptor descriptor) {
        var name = descriptor.getName();
        var url = descriptor.getUrl();
        if (url.isEmpty()) {
            return text(name);
        }
        return a(name).withHref(url);
    }

    private static DomContent getIcon(final ParserDescriptor descriptor) {
        var url = descriptor.getIconUrl();
        if (url.isEmpty()) {
            return text("-");
        }
        return img().withSrc(url).withAlt(descriptor.getName()).attr("height", "64").attr("width", 64);
    }
}
