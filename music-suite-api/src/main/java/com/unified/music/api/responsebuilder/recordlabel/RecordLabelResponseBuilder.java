package com.unified.music.api.responsebuilder.recordlabel;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.recordlabel.RecordLabel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class RecordLabelResponseBuilder {

    @Autowired
    private FileUrlResolver fileUrlResolver;
    
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public RecordLabel build(RecordLabel recordLabel) throws Exception {

        if(recordLabel != null){

            if(recordLabel.getPrompt().getPromptFile() != null){

                if(new File(FileNameResolver.resolveFileName(recordLabel.getPrompt().getPromptFile())).exists()){
//                    recordLabel.getPrompt().setPromptUrl(fileUrlResolver.resolveUrl("/record-label/"+recordLabel.getId()+"/promptFile"));
                	recordLabel.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + recordLabel.getPrompt().getPromptFile());
                }


            }

            recordLabel.getTranslationList().stream().forEach(t -> {

                if(t.getPrompt().getPromptFile() != null){

                    if(new File(FileNameResolver.resolveFileName(t.getPrompt().getPromptFile())).exists()){
//                    	String url = fileUrlResolver.resolveUrl("/record-label/"+recordLabel.getId()+"/translation/"+t.getId()+"/promptFile");                    	
//                        t.getPrompt().setPromptUrl(url);
                    	t.getPrompt().setPromptUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + t.getPrompt().getPromptFile());
                    }


                }

            });

        }

        return recordLabel;

    }

}
