package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.callergroup.CallerGroup;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.schedule.Schedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.sql.SQLException;
import java.util.List;

@Mapper
public interface CallerListMapper {

    public List<CallerList> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<CallerList> getByProfileMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId
    		) throws SQLException;
    
    public List<CallerList> getFilteredByProfileMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("keyword") String keyword,
    		@Param("limit") Integer limit, 
    		@Param("offset") Integer offset,
    		@Param("startDate") String startDate,
    		@Param("endDate") String endDate
    		) throws SQLException;
    
    public int countFilteredByProfileMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("keyword") String keyword,
    		@Param("startDate") String startDate,
    		@Param("endDate") String endDate
    		) throws SQLException;
    
    public List<CallerList> getActiveOnlyByProfileMsisdnCallerMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("callerMsisdn") long callerMsisdn, 
    		@Param("serviceId") int serviceId) throws SQLException;
    
    public List<CallerList> getCallerGroupActiveOnlyByProfileMsisdnCallerMsisdnAndServiceId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("callerMsisdn") long callerMsisdn, 
    		@Param("serviceId") int serviceId) throws SQLException;

    public List<CallerList> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public List<CallerList> getByPlaylistId(@Param("playlistId") long playlistId) throws SQLException;

    public List<CallerList> getByKeymapId(@Param("keymapId") long keymapId) throws SQLException;

    public List<CallerList> getByScheduleId(@Param("scheduleId") long scheduleId) throws SQLException;

    public CallerList getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;
    
    public CallerList getByProfileMsisdnAndCallerMsisdn(@Param("profileMsisdn") long profileMsisdn, @Param("callerMsisdn") long callerMsisdn) throws SQLException;
    
    public CallerList getByProfileMsisdnAndCallerMsisdnAndCallerGroupId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("callerMsisdn") long callerMsisdn, 
    		@Param("callerGroupId") long callerGroupId) throws SQLException;

    public int insert(CallerList callerList) throws SQLException;

    public int update(CallerList callerList) throws SQLException;

    public int enableOrDisable(CallerList callerList) throws SQLException;

    public int assignCallerGroup(CallerGroup callerGroup) throws SQLException;

    public int unassignCallerGroup(CallerGroup callerGroup) throws SQLException;

    public int unassignCollection(Collection collection) throws SQLException;

    public int unassignPlaylist(Playlist playlist) throws SQLException;

    public int unassignKeymap(Keymap keymap) throws SQLException;

    public int unassignSchedule(Schedule schedule) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;
    
    public int deleteByProfileMsisdnAndCallerMsisdn(@Param("profileMsisdn") long profileMsisdn, @Param("callerMsisdn") long callerMsisdn) throws SQLException;

}
