package com.unified.music.api.utils.extractor;

import com.unified.music.core.dao.mapper.BundleItemMapper;
import com.unified.music.entities.bundle.BundleItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BundleItemBatchExtractor {

    @Autowired
    BundleItemMapper bundleItemMapper;

    public List<BundleItem> extractIds(String bundleItemIds){

        if(bundleItemIds == null || bundleItemIds.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(bundleItemIds.split(",")).map(s -> s.trim()).distinct().map((String bundleItemIdString) -> {

                try {
                    return bundleItemMapper.getById(Long.parseLong(bundleItemIdString));
                } catch(Exception e){
                    throw new RuntimeException(e);
                }

            }).collect(Collectors.toList());

        }

    }

}
