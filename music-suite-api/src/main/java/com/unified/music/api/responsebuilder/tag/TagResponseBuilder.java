package com.unified.music.api.responsebuilder.tag;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.tag.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class TagResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;

    public Tag build(Tag tag) throws Exception {

        if(tag != null){

            if(tag.getPrompt().getPromptFile() != null){

                if(new File(FileNameResolver.resolveFileName(tag.getPrompt().getPromptFile())).exists()){
                    tag.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/tag/"+tag.getId()+"/promptFile"));
                }


            }

            tag.getTranslationList().stream().forEach(t -> {

                if(t.getPrompt().getPromptFile() != null){

                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
                        t.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/tag/"+tag.getId()+"/translation/"+t.getId()+"/promptFile"));
                    }


                }

            });

        }

        return tag;

    }

}
