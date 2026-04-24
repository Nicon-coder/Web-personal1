import com.fasterxml.jackson.annotation.JsonProperty;

public class Root {
	private String name;
	private Boolean private;
	private String version;
	private String type;
	private Scripts scripts;
	private Dependencies dependencies;
	private DevDependencies devDependencies;

	public Root(String name, Boolean private, String version, String type, Scripts scripts, Dependencies dependencies, DevDependencies devDependencies) {
		this.name = name;
		this.private = private;
		this.version = version;
		this.type = type;
		this.scripts = scripts;
		this.dependencies = dependencies;
		this.devDependencies = devDependencies;
	}

	public String getName() {
		return this.name;
	}

	public Boolean getPrivate() {
		return this.private;
	}

	public String getVersion() {
		return this.version;
	}

	public String getType() {
		return this.type;
	}

	public Scripts getScripts() {
		return this.scripts;
	}

	public Dependencies getDependencies() {
		return this.dependencies;
	}

	public DevDependencies getDevDependencies() {
		return this.devDependencies;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrivate(Boolean private) {
		this.private = private;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setScripts(Scripts scripts) {
		this.scripts = scripts;
	}

	public void setDependencies(Dependencies dependencies) {
		this.dependencies = dependencies;
	}

	public void setDevDependencies(DevDependencies devDependencies) {
		this.devDependencies = devDependencies;
	}
}

public class Scripts {
	private String dev;
	private String build;
	private String preview;
	private String clean;
	private String lint;

	public Scripts(String dev, String build, String preview, String clean, String lint) {
		this.dev = dev;
		this.build = build;
		this.preview = preview;
		this.clean = clean;
		this.lint = lint;
	}

	public String getDev() {
		return this.dev;
	}

	public String getBuild() {
		return this.build;
	}

	public String getPreview() {
		return this.preview;
	}

	public String getClean() {
		return this.clean;
	}

	public String getLint() {
		return this.lint;
	}

	public void setDev(String dev) {
		this.dev = dev;
	}

	public void setBuild(String build) {
		this.build = build;
	}

	public void setPreview(String preview) {
		this.preview = preview;
	}

	public void setClean(String clean) {
		this.clean = clean;
	}

	public void setLint(String lint) {
		this.lint = lint;
	}
}

public class Dependencies {
    @JsonProperty("@google/genai")
	private String googleGenai;
    @JsonProperty("@tailwindcss/vite")
	private String tailwindcssVite;
    @JsonProperty("@vitejs/plugin-react")
	private String vitejsPluginReact;
    @JsonProperty("lucide-react")
	private String lucideReact;
	private String react;
    @JsonProperty("react-dom")
	private String reactDom;
	private String vite;
	private String express;
	private String dotenv;
	private String motion;

	public Dependencies(String googleGenai, String tailwindcssVite, String vitejsPluginReact, String lucideReact, String react, String reactDom, String vite, String express, String dotenv, String motion) {
		this.googleGenai = googleGenai;
		this.tailwindcssVite = tailwindcssVite;
		this.vitejsPluginReact = vitejsPluginReact;
		this.lucideReact = lucideReact;
		this.react = react;
		this.reactDom = reactDom;
		this.vite = vite;
		this.express = express;
		this.dotenv = dotenv;
		this.motion = motion;
	}

	public String getGoogleGenai() {
		return this.googleGenai;
	}

	public String getTailwindcssVite() {
		return this.tailwindcssVite;
	}

	public String getVitejsPluginReact() {
		return this.vitejsPluginReact;
	}

	public String getLucideReact() {
		return this.lucideReact;
	}

	public String getReact() {
		return this.react;
	}

	public String getReactDom() {
		return this.reactDom;
	}

	public String getVite() {
		return this.vite;
	}

	public String getExpress() {
		return this.express;
	}

	public String getDotenv() {
		return this.dotenv;
	}

	public String getMotion() {
		return this.motion;
	}

	public void setGoogleGenai(String googleGenai) {
		this.googleGenai = googleGenai;
	}

	public void setTailwindcssVite(String tailwindcssVite) {
		this.tailwindcssVite = tailwindcssVite;
	}

	public void setVitejsPluginReact(String vitejsPluginReact) {
		this.vitejsPluginReact = vitejsPluginReact;
	}

	public void setLucideReact(String lucideReact) {
		this.lucideReact = lucideReact;
	}

	public void setReact(String react) {
		this.react = react;
	}

	public void setReactDom(String reactDom) {
		this.reactDom = reactDom;
	}

	public void setVite(String vite) {
		this.vite = vite;
	}

	public void setExpress(String express) {
		this.express = express;
	}

	public void setDotenv(String dotenv) {
		this.dotenv = dotenv;
	}

	public void setMotion(String motion) {
		this.motion = motion;
	}
}

public class DevDependencies {
    @JsonProperty("@types/node")
	private String typesNode;
	private String autoprefixer;
	private String tailwindcss;
	private String tsx;
	private String typescript;
	private String vite;
    @JsonProperty("@types/express")
	private String typesExpress;

	public DevDependencies(String typesNode, String autoprefixer, String tailwindcss, String tsx, String typescript, String vite, String typesExpress) {
		this.typesNode = typesNode;
		this.autoprefixer = autoprefixer;
		this.tailwindcss = tailwindcss;
		this.tsx = tsx;
		this.typescript = typescript;
		this.vite = vite;
		this.typesExpress = typesExpress;
	}

	public String getTypesNode() {
		return this.typesNode;
	}

	public String getAutoprefixer() {
		return this.autoprefixer;
	}

	public String getTailwindcss() {
		return this.tailwindcss;
	}

	public String getTsx() {
		return this.tsx;
	}

	public String getTypescript() {
		return this.typescript;
	}

	public String getVite() {
		return this.vite;
	}

	public String getTypesExpress() {
		return this.typesExpress;
	}

	public void setTypesNode(String typesNode) {
		this.typesNode = typesNode;
	}

	public void setAutoprefixer(String autoprefixer) {
		this.autoprefixer = autoprefixer;
	}

	public void setTailwindcss(String tailwindcss) {
		this.tailwindcss = tailwindcss;
	}

	public void setTsx(String tsx) {
		this.tsx = tsx;
	}

	public void setTypescript(String typescript) {
		this.typescript = typescript;
	}

	public void setVite(String vite) {
		this.vite = vite;
	}

	public void setTypesExpress(String typesExpress) {
		this.typesExpress = typesExpress;
	}
}

