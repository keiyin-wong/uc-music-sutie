package com.unified.music.api.responsebuilder.recordedcontent;

import com.unified.music.api.utils.extractor.ServiceBatchExtractor;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.entities.recordedcontent.RecordedContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.stream.Collectors;

@Component
public class RecordedContentResponseBuilder {

    @Autowired
    FileUrlResolver fileUrlResolver;

    public RecordedContent build(RecordedContent recordedContent) throws Exception {

        if(recordedContent != null){

            if(recordedContent.getFile() != null){

                if(new File(FileNameResolver.resolveFileName(recordedContent.getFile())).exists()){
                    recordedContent.setUrl(fileUrlResolver.resolveUrl("/profile/"+recordedContent.getProfileMsisdn()+"/recorded-content/"+recordedContent.getId()+"/file"));
                }

            }

            recordedContent.setServiceList(ServiceBatchExtractor.extractIds(recordedContent.getRecordedContentServiceList()
                    .stream().map(rcs -> rcs.getServiceId()).collect(Collectors.toList())));

        }

        return recordedContent;

    }

}
