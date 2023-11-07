package com.unified.music.api.responsebuilder.recursiveschedule;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RecursiveScheduleResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    public RecursiveSchedule build(RecursiveSchedule recursiveSchedule) throws Exception {

        if(recursiveSchedule != null){

            recursiveSchedule.setCollection(collectionResponseBuilder.build(recursiveSchedule.getCollection()));
            recursiveSchedule.setPlaylist(playlistResponseBuilder.build(recursiveSchedule.getPlaylist()));
            recursiveSchedule.setKeymap(keymapResponseBuilder.build(recursiveSchedule.getKeymap()));

        }

        return recursiveSchedule;

    }

}
