package com.unified.music.profile.dao.mapper;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.profileextension.ProfileExtension;

@Mapper
public interface ProfileExtensionMapper {

    public List<ProfileExtension> getByDefaultCollectionId(@Param("defaultCollectionId") long defaultCollectionId) throws SQLException;

    public List<ProfileExtension> getByDefaultPlaylistId(@Param("defaultPlaylistId") long defaultPlaylistId) throws SQLException;

    public List<ProfileExtension> getByDefaultKeymapId(@Param("defaultKeymapId") long defaultKeymapId) throws SQLException;

    public List<ProfileExtension> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;
    
    public ProfileExtension getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public ProfileExtension getByProfileMsisdnServiceIdAndServicePackageId(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId, 
    		@Param("servicePackageId") int servicePackageId) throws SQLException;
    
    public int insert(ProfileExtension profileExtension) throws SQLException;

    public int update(ProfileExtension profileExtension) throws SQLException;
    
    public int updateGlobalCurrentPosition(
    		@Param("profileMsisdn") long profileMsisdn, 
    		@Param("serviceId") int serviceId,
    		@Param("globalCurrentPosition") int globalCurrentPosition) 
    	throws SQLException;

    public int enableOrDisable(ProfileExtension profileExtension) throws SQLException;
    
    public int userEnableOrDisable(ProfileExtension profileExtension) throws SQLException;

    public int unassignDefaultCollection(Collection collection) throws SQLException;

    public int unassignDefaultPlaylist(Playlist playlist) throws SQLException;

    public int unassignDefaultKeymap(Keymap keymap) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int archive(ProfileExtension profileExtension) throws SQLException;

}
