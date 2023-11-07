package com.unified.music.api.utils.extractor;

import com.unified.music.entities.genre.Genre;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GenreBatchExtractor {

    public static List<Genre> extractIds(String genreIds){

        if(genreIds == null || genreIds.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(genreIds.split(",")).map(s -> s.trim()).distinct().map((String genreIdString) -> {

                Genre genre = new Genre();
                genre.setId(Long.parseLong(genreIdString));

                return genre;

            }).collect(Collectors.toList());

        }

    }
}
