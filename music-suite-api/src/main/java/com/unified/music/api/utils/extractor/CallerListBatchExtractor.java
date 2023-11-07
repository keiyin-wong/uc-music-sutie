package com.unified.music.api.utils.extractor;

import com.unified.music.entities.callerlist.CallerList;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CallerListBatchExtractor {

    public static List<CallerList> extractIds(String callerListIds){

        if(callerListIds == null || callerListIds.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(callerListIds.split(",")).map(s -> s.trim()).distinct().map((String callerListIdString) -> {

                CallerList callerList = new CallerList();
                callerList.setId(Long.parseLong(callerListIdString));

                return callerList;

            }).collect(Collectors.toList());

        }

    }

}
