package com.unified.music.api.utils.extractor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PromptTempFileIdsBatchExtractor {

    public static List<String> extractPromptTempFileIds(String promptTempFileIds){

        if(promptTempFileIds == null || promptTempFileIds.isEmpty()){
            return new ArrayList<>();
        }
        else {
            return Arrays.stream(promptTempFileIds.split(",")).map(String::trim).distinct().collect(Collectors.toList());
        }

    }

}
