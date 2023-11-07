package com.unified.music.api.provider;

import javax.annotation.PostConstruct;
import javax.ws.rs.ext.ContextResolver;
import javax.ws.rs.ext.Provider;
import org.apache.ibatis.javassist.util.proxy.MethodHandler;
import org.springframework.beans.factory.annotation.Autowired;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.unified.music.entities.Prompt;
import com.unified.music.entities.Translation;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.language.Language;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profile.Profile;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.service.Service;

/**
 * Reference : https://stackoverflow.com/a/31703546/90101
 * @author tt_oon
 *
 */
@Provider
public class ObjectMapperContextResolver implements ContextResolver<ObjectMapper>{
	
	@Autowired
	private ObjectMapper mapper;
	
	public ObjectMapperContextResolver() {
        super();
    }
	
	@PostConstruct
	public void init(){
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);        
        mapper.setSerializationInclusion(Include.NON_NULL);
        mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);  
        
        mapper.addMixIn(Translation.class, JavassistProxyView.class);
        mapper.addMixIn(Profile.class, JavassistProxyView.class);
        mapper.addMixIn(ProfileExtension.class, JavassistProxyView.class);
        mapper.addMixIn(Collection.class, JavassistProxyView.class);
        mapper.addMixIn(Playlist.class, JavassistProxyView.class);
        mapper.addMixIn(Keymap.class, JavassistProxyView.class);
        mapper.addMixIn(Service.class, JavassistProxyView.class);
        mapper.addMixIn(Language.class, JavassistProxyView.class);
        mapper.addMixIn(Prompt.class, JavassistProxyView.class);
	}

	@Override
	public ObjectMapper getContext(Class<?> type) {
		return mapper;
	}
}

interface JavassistProxyView {
	@JsonIgnore MethodHandler getHandler();
}