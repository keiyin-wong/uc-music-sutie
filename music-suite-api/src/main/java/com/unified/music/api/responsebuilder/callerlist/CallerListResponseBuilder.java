package com.unified.music.api.responsebuilder.callerlist;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.api.responsebuilder.schedule.ScheduleResponseBuilder;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.callerlist.CallerListWeb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CallerListResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    @Autowired
    ScheduleResponseBuilder scheduleResponseBuilder;

    public CallerList build(CallerList callerList) throws Exception {

        if(callerList != null){

            callerList.setCollection(collectionResponseBuilder.build(callerList.getCollection()));
            callerList.setPlaylist(playlistResponseBuilder.build(callerList.getPlaylist()));
            callerList.setKeymap(keymapResponseBuilder.build(callerList.getKeymap()));
            callerList.setSchedule(scheduleResponseBuilder.build(callerList.getSchedule()));

        	CallerListWeb callerListWeb = new CallerListWeb();
        	callerListWeb.setGreetingEnabled(callerList.isGreetingEnabled());
        	callerListWeb.setGreeting(callerList.getGreeting());
        	callerListWeb.setCollection(callerList.getCollection());
        	callerList.setCallerListWeb(callerListWeb);
        }

        return callerList;

    }

}
