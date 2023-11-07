package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.collection.Collection;
import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.playlist.Playlist;
import com.unified.music.entities.prefix.Prefix;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface PrefixMapper {

    public List<Prefix> getByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public List<Prefix> getByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public Prefix getByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

    public int insert(Prefix prefix) throws SQLException;

    public int update(Prefix prefix) throws SQLException;

    public int enableOrDisable(Prefix prefix) throws SQLException;

    public int unassignCollection(Collection collection) throws SQLException;

    public int unassignPlaylist(Playlist playlist) throws SQLException;

    public int unassignKeymap(Keymap keymap) throws SQLException;

    public int deleteByProfileMsisdn(@Param("profileMsisdn") long profileMsisdn) throws SQLException;

    public int deleteByProfileMsisdnAndServiceId(@Param("profileMsisdn") long profileMsisdn, @Param("serviceId") int serviceId) throws SQLException;

    public int deleteByProfileMsisdnAndId(@Param("profileMsisdn") long profileMsisdn, @Param("id") long id) throws SQLException;

}
