package com.unified.music.api.responsebuilder.collection;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedErrorException;
import com.unified.music.api.responsebuilder.downloadedcontent.DownloadedContentResponseBuilder;
import com.unified.music.api.responsebuilder.recordedcontent.RecordedContentResponseBuilder;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class CollectionResponseBuilder {

    @Autowired
    DownloadedContentResponseBuilder downloadedContentResponseBuilder;

    @Autowired
    RecordedContentResponseBuilder recordedContentResponseBuilder;

    public Collection build(Collection collection) throws Exception {

        if(collection != null){

            if(collection.getDownloadedContent() != null){
                collection.setDownloadedContent(downloadedContentResponseBuilder.build(collection.getDownloadedContent()));
            }
            else if(collection.getRecordedContent() != null){
                collection.setRecordedContent(recordedContentResponseBuilder.build(collection.getRecordedContent()));
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, Collection.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                DownloadedContent.class.getSimpleName(),
                                DownloadedBundle.class.getSimpleName()
                        ));
            }

        }

        return collection;

    }

}
