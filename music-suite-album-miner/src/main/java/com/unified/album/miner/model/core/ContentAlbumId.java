package com.unified.album.miner.model.core;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

public class ContentAlbumId implements java.io.Serializable {

	private Integer contentId;

	private Integer albumId;
	
	public ContentAlbumId() {
		
	}

	public ContentAlbumId(Integer contentId, Integer albumId) {
		this.contentId = contentId;
		this.albumId = albumId;
	}

	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContentAlbumId contentAlbumId = (ContentAlbumId) o;
        return contentId.equals(contentAlbumId.contentId) &&
        		albumId.equals(contentAlbumId.albumId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contentId, albumId);
    }

}
