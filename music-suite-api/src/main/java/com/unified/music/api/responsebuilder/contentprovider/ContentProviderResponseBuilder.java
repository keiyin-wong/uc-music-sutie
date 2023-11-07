package com.unified.music.api.responsebuilder.contentprovider;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.contentprovider.ContentProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class ContentProviderResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;

    public ContentProvider build(ContentProvider contentProvider) throws Exception {

        if(contentProvider != null){

            if(contentProvider.getPrompt().getPromptFile() != null){

                if(new File(FileNameResolver.resolveFileName(contentProvider.getPrompt().getPromptFile())).exists()){
                    contentProvider.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/content-provider/"+contentProvider.getId()+"/promptFile"));
                }


            }

            contentProvider.getTranslationList().stream().forEach(t -> {

                if(t.getPrompt().getPromptFile() != null){

                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/content-provider/"+contentProvider.getId()+"/translation/"+t.getId()+"/promptFile"));
                    }


                }

            });
            
            if (contentProvider.getEmailGroup() != null && !contentProvider.getEmailGroup().isEmpty()) {
            	contentProvider.setEmailGroupList(Stream.of(contentProvider.getEmailGroup().split(",", -1)).collect(Collectors.toList()));
            }

        }

        return contentProvider;

    }

}
