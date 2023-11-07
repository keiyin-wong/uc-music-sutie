package com.unified.music.entities.search;

import java.util.List;
import com.unified.music.entities.album.Album;
import com.unified.music.entities.artist.Artist;
import com.unified.music.entities.content.Content;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel
@ToString
public class SearchLists {
	
	@ApiModelProperty( value = "Current page number", required = true)
	private Integer pageNumber;
	@ApiModelProperty( value = "Current limit per page", required = true)
	private Integer pageSize;
	@ApiModelProperty( value = "Total page count base on total record and limit per page", required = true)
	private Integer totalPages;
	@ApiModelProperty( value = "Total record count", required = true)
	private int totalRecords;
	
	private List<Content> contentList;
	private List<Album> albumList;
	private List<Artist> artistList;
	
	@ApiModelProperty(required = true)
	public List<Content> getContentList() {
		return contentList;
	}
	
	public void setContentList(List<Content> contentList) {
		this.contentList = contentList;
	}
	
	@ApiModelProperty(required = true)
	public List<Album> getAlbumList() {
		return albumList;
	}
	
	public void setAlbumList(List<Album> albumList) {
		this.albumList = albumList;
	}
	
	@ApiModelProperty(required = true)
	public List<Artist> getArtistList() {
		return artistList;
	}
	
	public void setArtistList(List<Artist> artistList) {
		this.artistList = artistList;
	}

	public Integer getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(Integer pageNumber) {
		this.pageNumber = pageNumber;
	}

	public Integer getPageSize() {
		return pageSize;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}

	public Integer getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(Integer totalPages) {
		this.totalPages = totalPages;
	}

	public int getTotalRecords() {
		return totalRecords;
	}

	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}
	
	
}
