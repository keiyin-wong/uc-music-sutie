package com.unified.music.profile.dao.mapper;

import com.unified.music.entities.keymap.Keymap;
import com.unified.music.entities.keymap.KeymapPart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.sql.SQLException;
import java.util.List;

@Mapper
public interface KeymapPartMapper {

    public List<KeymapPart> getByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

    public int insertByKeymap(Keymap keymap) throws SQLException;

    public int deleteByKeymapId(@Param("keymapId") long keymapId) throws SQLException;

    public int deleteById(@Param("id") long id) throws SQLException;

    public int deleteByCollectionId(@Param("collectionId") long collectionId) throws SQLException;

}
