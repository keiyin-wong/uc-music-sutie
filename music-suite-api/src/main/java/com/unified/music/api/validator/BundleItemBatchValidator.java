package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.AlreadyDownloadedException;
import com.unified.music.api.exception.fail.CodeDisabledException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.core.dao.mapper.BundleItemMapper;
import com.unified.music.entities.bundle.Bundle;
import com.unified.music.entities.bundle.BundleItem;
import com.unified.music.entities.content.Content;
import com.unified.music.entities.downloadedcontent.DownloadedContent;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.DownloadedContentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BundleItemBatchValidator {

    @Autowired
    BundleItemMapper bundleItemMapper;

    @Autowired
    DownloadedContentMapper downloadedContentMapper;

    @Autowired
    ProfileExtensionValidator profileExtensionValidator;

    public void validateIds(String bundleItemIds, Bundle bundle, long msisdn){

        List<Long> bundleActualBundleItemIdList = bundle.getBundleItemList().stream()
                .map(bi -> bi.getId()).collect(Collectors.toList());

        List<String> bundleItemIdStringList = Arrays.asList(bundleItemIds.split(","));

        this.validateBundleItem(bundleItemIdStringList.stream().map(strBundleItemId -> {

            try {

                long bundleItemId;

                try {
                    bundleItemId = Long.parseLong(strBundleItemId);
                }
                catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                            .set(ApiException.Metadata.ID, strBundleItemId);
                }

                if(!bundleActualBundleItemIdList.contains(bundleItemId)){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                            .set(ApiException.Metadata.ID, bundleItemId);
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                BundleItem bundleItem = bundleItemMapper.getById(bundleItemId);

                if(bundleItem == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, BundleItem.class.getSimpleName())
                            .set(ApiException.Metadata.ID, bundleItemId);
                }
                else {
                    return bundleItem;
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }


        }).collect(Collectors.toList()), msisdn);

    }

    public void validateBundleItem(List<BundleItem> bundleItemList, long msisdn){

        bundleItemList.stream().forEach((BundleItem bundleItem) -> {

            try {

                if(!bundleItem.getService().isEnabled()){
                    throw new CodeDisabledException()
                            .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                            .set(ApiException.Metadata.CODE, bundleItem.getService().getCode());
                }

                // profileExtensionValidator.validateProfileExtension(msisdn, bundleItem.getService());

                DownloadedContent downloadedContent = downloadedContentMapper.getByProfileMsisdnContentIdServiceId(msisdn, bundleItem.getContent().getId(), bundleItem.getService().getId());

                if(downloadedContent != null){
                    throw new AlreadyDownloadedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Content.class.getSimpleName())
                            .set(ApiException.Metadata.ID, downloadedContent.getContent().getId());
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
