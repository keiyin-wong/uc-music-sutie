package com.unified.music.marketing.daemon.groovy;

import javax.annotation.PostConstruct;
import javax.script.Bindings;
import javax.script.Compilable;
import javax.script.CompiledScript;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import com.unified.music.marketing.daemon.DaemonMapper;

@Component
public class GroovyScriptLoader {
	
	@Autowired
	@Qualifier(value="daemonMapper")
	private DaemonMapper daemonMapper;
	
	private Logger log = LoggerFactory.getLogger(this.getClass());

	private ScriptEngineManager manager = new ScriptEngineManager();
	private ScriptEngine engine = manager.getEngineByName("groovy");
	private CompiledScript currentScript = null;
	private CompiledScript currentScriptBundle = null;
	private Compilable compiler;
	
	@PostConstruct
	public void loadGroovyScript() {	
		currentScript = null;
		compiler = (Compilable) engine;
		
		try {
			String scriptText = daemonMapper.getSystemParaValue("PRE_PROV_CRITERIA");
			currentScript = compiler.compile(scriptText);
			
			scriptText = daemonMapper.getSystemParaValue("PRE_PROV_BUNDLE_CRITERIA");
			currentScriptBundle = compiler.compile(scriptText);
		} catch (ScriptException e) {
			log.error("Exeception when evaluating script", e);
		} catch (Exception e) {
			log.error("Unknown exception!", e);
		}
		Assert.notNull(currentScript, "Groovy script PRE_PROV_CRITERIA is not loaded and null.");
		Assert.notNull(currentScriptBundle, "Groovy script PRE_PROV_BUNDLE_CRITERIA is not loaded and null.");
	}
	
	public Bindings createBindings(){
		return engine.createBindings();
	}
	
	public CompiledScript getScript(){
		return currentScript;
	}
	
	public CompiledScript getScriptBundle(){
		return currentScriptBundle;
	}
	
	public void reloadGroovyScript() {
		loadGroovyScript();
	}
	
}
