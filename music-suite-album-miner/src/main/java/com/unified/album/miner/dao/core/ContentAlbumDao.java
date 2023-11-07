package com.unified.album.miner.dao.core;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.unified.album.miner.model.core.ContentAlbum;
import com.unified.album.miner.model.core.ContentAlbumId;

/**
*/
@Repository
@Transactional("coreTransactionManager")
public interface ContentAlbumDao extends JpaRepository<ContentAlbum, ContentAlbumId>, JpaSpecificationExecutor<ContentAlbum> {
	
	@Modifying
	@Query(value = "DELETE FROM content_albums WHERE album_id = :albumId", nativeQuery = true)
	void deleteByAlbumId(@Param("albumId") Integer albumId);
}
