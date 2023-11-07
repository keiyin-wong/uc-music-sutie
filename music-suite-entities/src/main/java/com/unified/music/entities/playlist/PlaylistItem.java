package com.unified.music.entities.playlist;

import com.unified.music.entities.collection.Collection;
import lombok.ToString;

@ToString
public class PlaylistItem {

    private long id;
    private Collection collection;

    public void setId(long id) {
        this.id = id;
    }

    public void setCollection(Collection collection) {
        this.collection = collection;
    }


    public long getId() {
        return id;
    }

    public Collection getCollection() {
        return collection;
    }

}
