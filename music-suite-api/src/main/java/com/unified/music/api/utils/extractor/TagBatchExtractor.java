package com.unified.music.api.utils.extractor;

import com.unified.music.entities.tag.Tag;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TagBatchExtractor {

    public static List<Tag> extractIds(String tagIds){

        if(tagIds == null || tagIds.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(tagIds.split(",")).map(s -> s.trim()).distinct().map((String tagIdString) -> {

                Tag tag = new Tag();
                tag.setId(Long.parseLong(tagIdString));

                return tag;

            }).collect(Collectors.toList());

        }

    }

    public static List<Tag> extractNames(String tagNames){

        if(tagNames == null || tagNames.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(tagNames.split(",")).distinct().map((String tagIdString) -> {

                Tag tag = new Tag();
                tag.setName(tagIdString.trim());

                return tag;

            }).collect(Collectors.toList());

        }

    }
}
