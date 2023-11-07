package com.unified.music.api.responsebuilder.playlist;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.playlist.PlaylistItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class PlaylistResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    public Playlist build(Playlist playlist) throws Exception {

        if(playlist != null){

            playlist.setPlaylistItemList(playlist.getPlaylistItemList().stream()
                    .map((PlaylistItem pi) -> {

                        try {

                            pi.setCollection(collectionResponseBuilder.build(pi.getCollection()));

                            return pi;

                        } catch (Exception e){
                            throw new RuntimeException(e);
                        }

                    }).collect(Collectors.toList()));

        }

        return playlist;

    }

}
