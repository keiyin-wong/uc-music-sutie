package com.unified.music.api.utils.extractor;

import com.unified.music.entities.artist.Artist;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ArtistBatchExtractor {

    public static List<Artist> extractFromIds(String artistIds){

        if(artistIds == null || artistIds.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(artistIds.split(",")).map(s -> s.trim()).distinct().map((String artistIdString) -> {

                Artist artist = new Artist();
                artist.setId(Long.parseLong(artistIdString));

                return artist;

            }).collect(Collectors.toList());

        }

    }
}
