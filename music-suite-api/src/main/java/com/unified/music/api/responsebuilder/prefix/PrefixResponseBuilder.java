package com.unified.music.api.responsebuilder.prefix;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.entities.prefix.Prefix;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PrefixResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    public Prefix build(Prefix prefix) throws Exception {

        if(prefix != null){

            prefix.setCollection(collectionResponseBuilder.build(prefix.getCollection()));
            prefix.setPlaylist(playlistResponseBuilder.build(prefix.getPlaylist()));
            prefix.setKeymap(keymapResponseBuilder.build(prefix.getKeymap()));

        }

        return prefix;

    }

}
