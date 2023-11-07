package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.schedule.Schedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface ScheduleMapper {

    public List<Schedule> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<Schedule> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<Schedule> getActiveOnlyByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public List<Schedule> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public List<Schedule> getByPlaylistId(@Param("playlistId") long playlistId) throws SQLException;

    public List<Schedule> getByKeymapId(@Param("keymapId") long keymapId) throws SQLException;

    public Schedule getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int insert(Schedule schedule) throws SQLException;

    public int update(Schedule schedule) throws SQLException;

    public int enableOrDisable(Schedule schedule) throws SQLException;

    public int unassignCollection(Collection collection) throws SQLException;

    public int unassignPlaylist(Playlist playlist) throws SQLException;

    public int unassignKeymap(Keymap keymap) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

}
