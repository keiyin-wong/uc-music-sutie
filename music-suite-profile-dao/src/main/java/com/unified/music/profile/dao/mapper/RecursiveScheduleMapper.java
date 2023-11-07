package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.recursiveschedule.RecursiveSchedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface RecursiveScheduleMapper {

    public List<RecursiveSchedule> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<RecursiveSchedule> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<RecursiveSchedule> getActiveOnlyByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<RecursiveSchedule> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public List<RecursiveSchedule> getByPlaylistId(@Param("playlistId") long playlistId) throws SQLException;

    public List<RecursiveSchedule> getByKeymapId(@Param("keymapId") long keymapId) throws SQLException;

    public RecursiveSchedule getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;
    
    public int insert(RecursiveSchedule recursiveSchedule) throws SQLException;

    public int update(RecursiveSchedule recursiveSchedule) throws SQLException;

    public int enableOrDisable(RecursiveSchedule recursiveSchedule) throws SQLException;

    public int unassignCollection(Collection collection) throws SQLException;

    public int unassignPlaylist(Playlist playlist) throws SQLException;

    public int unassignKeymap(Keymap keymap) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

}
