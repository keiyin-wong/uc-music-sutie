package com.unified.music.api.responsebuilder.curatedlistofbundles;

import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.unified.music.api.responsebuilder.bundle.BundleResponseBuilder;
import com.unified.music.entities.curatedlist.CuratedListOfBundles;

@Component
public class CuratedListOfBundlesResponseBuilder {
	
	@Autowired
	private BundleResponseBuilder bundleResponseBuilder;
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());

	public CuratedListOfBundles build (CuratedListOfBundles curatedListOfBundles) throws Exception {
		if (curatedListOfBundles != null) {
			
			if (curatedListOfBundles.getBundleList() != null && !curatedListOfBundles.getBundleList().isEmpty()) {
				
				curatedListOfBundles.setBundleList(curatedListOfBundles.getBundleList().stream().map(b -> {
					try {
						return bundleResponseBuilder.build(b);
					} catch (Exception e) {
						throw new RuntimeException(e);
					}
				}).collect(Collectors.toList()));
			}
		}
		
		return curatedListOfBundles;
	}
}
