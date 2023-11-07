package com.unified.music.api.responsebuilder.schedule;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.entities.schedule.Schedule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ScheduleResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    public Schedule build(Schedule schedule) throws Exception {

        if(schedule != null){

            schedule.setCollection(collectionResponseBuilder.build(schedule.getCollection()));
            schedule.setPlaylist(playlistResponseBuilder.build(schedule.getPlaylist()));
            schedule.setKeymap(keymapResponseBuilder.build(schedule.getKeymap()));

        }

        return schedule;

    }

}
