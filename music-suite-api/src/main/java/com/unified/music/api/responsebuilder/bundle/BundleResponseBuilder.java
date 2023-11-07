package com.unified.music.api.responsebuilder.bundle;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.bundle.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class BundleResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;

    public Bundle build(Bundle bundle) throws Exception {

        if(bundle != null){

            if(bundle.getPrompt().getPromptFile() != null){
                if(new File(FileNameResolver.resolveFileName(bundle.getPrompt().getPromptFile())).exists()){
                    bundle.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/bundle/"+bundle.getId()+"/promptFile"));
                }
            }
            
            bundle.getPictureList().stream().forEach(p -> {
                if(p.getPictureFile() != null){
                    if(new File(FileNameResolver.resolveFileName(p.getPictureFile())).exists()){
//                        p.setPictureUrl(fileUrlResolver.resolveUrl("/bundle/"+bundle.getId()+"/picture/"+p.getId()));
                    	p.setPictureUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + p.getPictureFile());
                    }
                }
            });
            
            bundle.getTranslationList().stream().forEach(t -> {
                if(t.getPrompt().getPromptFile() != null){
                    if(t.getPrompt().getPromptFile() != null){
                        if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
                            t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/bundle/"+bundle.getId()+"/translation/"+t.getId()+"/promptFile"));
                        }
                    }
                }
            });
        }
        return bundle;
    }
}
