package com.unified.music.api.responsebuilder.downloadedcontent;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedErrorException;
import com.unified.music.api.responsebuilder.RenewalResponseBuilder;
import com.unified.music.api.responsebuilder.content.ContentResponseBuilder;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.core.dao.mapper.BundleMapper;
import com.unified.music.core.dao.mapper.ContentMapper;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.content.FlatContent;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.downloadedcontent.FlatDownloadedContent;
import com.unified.music.entities.price.Price;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Arrays;
import java.util.stream.Collectors;

@Component
public class DownloadedContentResponseBuilder {

    @Autowired
    ContentMapper contentMapper;

    @Autowired
    BundleMapper bundleMapper;

    @Autowired
    PriceMapper priceMapper;

    @Autowired
    RenewalResponseBuilder renewalResponseBuilder;

    @Autowired
    ContentResponseBuilder contentResponseBuilder;
    
    public DownloadedContent build(DownloadedContent downloadedContent) throws Exception {

        if(downloadedContent != null){
        	
            Content content = contentMapper.getById(downloadedContent.getContent().getId());
            contentResponseBuilder.build(content);
            
            if(content != null){
                downloadedContent.setContent(content);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Content.class.getSimpleName()
                        ));
            }

            if(downloadedContent.getBundle().getId() != null){

                Bundle bundle = bundleMapper.getById(downloadedContent.getBundle().getId());

                if(bundle != null){
                    downloadedContent.setBundle(bundle);
                }
                else {
                    throw new DataRelatedErrorException()
                            .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                            .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                    Bundle.class.getSimpleName()
                            ));
                }

            }

            Price downloadPrice = priceMapper.getById(downloadedContent.getDownloadPrice().getId());

            if(downloadPrice != null){
                downloadedContent.setDownloadPrice(downloadPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

            Price renewalPrice = priceMapper.getById(downloadedContent.getRenewalPrice().getId());

            if(renewalPrice != null){
                downloadedContent.setRenewalPrice(renewalPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

            downloadedContent.setRenewalList(downloadedContent.getRenewalList().stream().map(r -> {

                try {
                    return renewalResponseBuilder.build(r);
                } catch(Exception e){
                    throw new RuntimeException(e);
                }

            }).collect(Collectors.toList()));

        }

        return downloadedContent;

    }
    
    public FlatDownloadedContent buildFlatten(FlatDownloadedContent downloadedContent, Integer serviceId) throws Exception {

        if(downloadedContent != null){
        	
            FlatContent content = contentMapper.getFlattenContentById(downloadedContent.getContent().getId(), serviceId);
            
            if(content != null){
            	content.getContentPlaybackList().stream().forEach(cp -> {
                    if(cp.getFile() != null){
                        if(new File(FileNameResolver.resolveFileName(cp.getFile())).exists()){
                        	cp.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + cp.getFile());
                        }
                    }
                });
                downloadedContent.setContent(content);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, FlatDownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Content.class.getSimpleName()
                        ));
            }

            Price downloadPrice = priceMapper.getById(downloadedContent.getDownloadPrice().getId());

            if(downloadPrice != null){
                downloadedContent.setDownloadPrice(downloadPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

            Price renewalPrice = priceMapper.getById(downloadedContent.getRenewalPrice().getId());

            if(renewalPrice != null){
                downloadedContent.setRenewalPrice(renewalPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedContent.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

        }

        return downloadedContent;

    }

}
