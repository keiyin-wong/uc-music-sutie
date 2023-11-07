package com.unified.music.api.responsebuilder.downloadedbundle;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.DataRelatedErrorException;
import com.unified.music.api.responsebuilder.RenewalResponseBuilder;
import com.unified.music.core.dao.mapper.BundleMapper;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.downloadedbundle.DownloadedBundle;
import com.unified.music.entities.price.Price;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.stream.Collectors;

@Component
public class DownloadedBundleResponseBuilder {

    @Autowired
    BundleMapper bundleMapper;

    @Autowired
    PriceMapper priceMapper;

    @Autowired
    RenewalResponseBuilder renewalResponseBuilder;

    public DownloadedBundle build(DownloadedBundle downloadedBundle) throws Exception {

        if(downloadedBundle != null){

            Bundle bundle = bundleMapper.getById(downloadedBundle.getBundle().getId());

            if(bundle != null){
                downloadedBundle.setBundle(bundle);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Bundle.class.getSimpleName()
                        ));
            }

            Price downloadPrice = priceMapper.getById(downloadedBundle.getDownloadPrice().getId());

            if(downloadPrice != null){
                downloadedBundle.setDownloadPrice(downloadPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

            Price renewalPrice = priceMapper.getById(downloadedBundle.getRenewalPrice().getId());

            if(renewalPrice != null){
                downloadedBundle.setRenewalPrice(renewalPrice);
            }
            else {
                throw new DataRelatedErrorException()
                        .set(ApiException.Metadata.ENTITY_NAME, DownloadedBundle.class.getSimpleName())
                        .set(ApiException.Metadata.RELATED_ENTITIES, Arrays.asList(
                                Price.class.getSimpleName()
                        ));
            }

            downloadedBundle.setRenewalList(downloadedBundle.getRenewalList().stream().map(r -> {

                try {
                    return renewalResponseBuilder.build(r);
                } catch(Exception e){
                    throw new RuntimeException(e);
                }

            }).collect(Collectors.toList()));

        }


        return downloadedBundle;

    }

}
