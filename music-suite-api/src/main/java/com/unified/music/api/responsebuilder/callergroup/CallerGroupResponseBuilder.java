package com.unified.music.api.responsebuilder.callergroup;

import com.unified.music.api.responsebuilder.callerlist.CallerListResponseBuilder;
import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.api.responsebuilder.keymap.KeymapResponseBuilder;
import com.unified.music.api.responsebuilder.playlist.PlaylistResponseBuilder;
import com.unified.music.api.responsebuilder.schedule.ScheduleResponseBuilder;
import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callergroup.CallerGroupWeb;
import com.unified.music.entities.callerlist.CallerList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CallerGroupResponseBuilder {

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    @Autowired
    PlaylistResponseBuilder playlistResponseBuilder;

    @Autowired
    KeymapResponseBuilder keymapResponseBuilder;

    @Autowired
    ScheduleResponseBuilder scheduleResponseBuilder;

    @Autowired
    CallerListResponseBuilder callerListResponseBuilder;

    public CallerGroup build(CallerGroup callerGroup) throws Exception {

        if(callerGroup != null) {

            callerGroup.setCollection(collectionResponseBuilder.build(callerGroup.getCollection()));
            callerGroup.setPlaylist(playlistResponseBuilder.build(callerGroup.getPlaylist()));
            callerGroup.setKeymap(keymapResponseBuilder.build(callerGroup.getKeymap()));
            callerGroup.setSchedule(scheduleResponseBuilder.build(callerGroup.getSchedule()));
            
            CallerGroupWeb callerGroupWeb = new CallerGroupWeb();
            callerGroupWeb.setGreetingEnabled(callerGroup.isGreetingEnabled());
            callerGroupWeb.setGreeting(callerGroup.getGreeting());
            callerGroupWeb.setCollection(callerGroup.getCollection());
            callerGroup.setCallerGroupWeb(callerGroupWeb);

            callerGroup.setCallerListList(callerGroup.getCallerListList().stream()
                    .map((CallerList cl) -> {

                        try {

                            return callerListResponseBuilder.build(cl);

                        } catch(Exception e){
                            throw new RuntimeException(e);
                        }
                    }).collect(Collectors.toList()));

        }

        return callerGroup;

    }

}
