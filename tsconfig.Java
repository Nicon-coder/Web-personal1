import com.fasterxml.jackson.annotation.JsonProperty;

public class Root {
	private CompilerOptions compilerOptions;

	public Root(CompilerOptions compilerOptions) {
		this.compilerOptions = compilerOptions;
	}

	public CompilerOptions getCompilerOptions() {
		return this.compilerOptions;
	}

	public void setCompilerOptions(CompilerOptions compilerOptions) {
		this.compilerOptions = compilerOptions;
	}
}

public class CompilerOptions {
	private String target;
	private Boolean experimentalDecorators;
	private Boolean useDefineForClassFields;
	private String module;
	private List<String> lib;
	private Boolean skipLibCheck;
	private String moduleResolution;
	private Boolean isolatedModules;
	private String moduleDetection;
	private Boolean allowJs;
	private String jsx;
	private Paths paths;
	private Boolean allowImportingTsExtensions;
	private Boolean noEmit;

	public CompilerOptions(String target, Boolean experimentalDecorators, Boolean useDefineForClassFields, String module, List<String> lib, Boolean skipLibCheck, String moduleResolution, Boolean isolatedModules, String moduleDetection, Boolean allowJs, String jsx, Paths paths, Boolean allowImportingTsExtensions, Boolean noEmit) {
		this.target = target;
		this.experimentalDecorators = experimentalDecorators;
		this.useDefineForClassFields = useDefineForClassFields;
		this.module = module;
		this.lib = lib;
		this.skipLibCheck = skipLibCheck;
		this.moduleResolution = moduleResolution;
		this.isolatedModules = isolatedModules;
		this.moduleDetection = moduleDetection;
		this.allowJs = allowJs;
		this.jsx = jsx;
		this.paths = paths;
		this.allowImportingTsExtensions = allowImportingTsExtensions;
		this.noEmit = noEmit;
	}

	public String getTarget() {
		return this.target;
	}

	public Boolean getExperimentalDecorators() {
		return this.experimentalDecorators;
	}

	public Boolean getUseDefineForClassFields() {
		return this.useDefineForClassFields;
	}

	public String getModule() {
		return this.module;
	}

	public List<String> getLib() {
		return this.lib;
	}

	public Boolean getSkipLibCheck() {
		return this.skipLibCheck;
	}

	public String getModuleResolution() {
		return this.moduleResolution;
	}

	public Boolean getIsolatedModules() {
		return this.isolatedModules;
	}

	public String getModuleDetection() {
		return this.moduleDetection;
	}

	public Boolean getAllowJs() {
		return this.allowJs;
	}

	public String getJsx() {
		return this.jsx;
	}

	public Paths getPaths() {
		return this.paths;
	}

	public Boolean getAllowImportingTsExtensions() {
		return this.allowImportingTsExtensions;
	}

	public Boolean getNoEmit() {
		return this.noEmit;
	}

	public void setTarget(String target) {
		this.target = target;
	}

	public void setExperimentalDecorators(Boolean experimentalDecorators) {
		this.experimentalDecorators = experimentalDecorators;
	}

	public void setUseDefineForClassFields(Boolean useDefineForClassFields) {
		this.useDefineForClassFields = useDefineForClassFields;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public void setLib(List<String> lib) {
		this.lib = lib;
	}

	public void setSkipLibCheck(Boolean skipLibCheck) {
		this.skipLibCheck = skipLibCheck;
	}

	public void setModuleResolution(String moduleResolution) {
		this.moduleResolution = moduleResolution;
	}

	public void setIsolatedModules(Boolean isolatedModules) {
		this.isolatedModules = isolatedModules;
	}

	public void setModuleDetection(String moduleDetection) {
		this.moduleDetection = moduleDetection;
	}

	public void setAllowJs(Boolean allowJs) {
		this.allowJs = allowJs;
	}

	public void setJsx(String jsx) {
		this.jsx = jsx;
	}

	public void setPaths(Paths paths) {
		this.paths = paths;
	}

	public void setAllowImportingTsExtensions(Boolean allowImportingTsExtensions) {
		this.allowImportingTsExtensions = allowImportingTsExtensions;
	}

	public void setNoEmit(Boolean noEmit) {
		this.noEmit = noEmit;
	}
}

public class Paths {
    @JsonProperty("@/*")
	private List<String> field;

	public Paths(List<String> field) {
		this.field = field;
	}

	public List<String> getField() {
		return this.field;
	}

	public void setField(List<String> field) {
		this.field = field;
	}
}

