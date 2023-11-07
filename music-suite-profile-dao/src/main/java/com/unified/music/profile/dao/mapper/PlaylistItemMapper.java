package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.playlist.PlaylistItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface PlaylistItemMapper {

    public List<PlaylistItem> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public int insertByPlaylist(Playlist playlist) throws SQLException;

    public int deleteByPlaylistId(@Param("playlistId") long playlistId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

    public int deleteByCollectionId(@Param("collectionId") long collectionId) throws SQLException;


}
