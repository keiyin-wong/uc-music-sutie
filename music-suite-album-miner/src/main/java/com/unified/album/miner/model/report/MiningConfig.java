package com.unified.album.miner.model.report;

import static javax.persistence.GenerationType.IDENTITY;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "top_n_mining_config")
public class MiningConfig implements java.io.Serializable {

	private Long id;

	private Integer genreId;

	private Integer granularity;

	private Integer threshold;

	private Integer targetAlbumId;

	public MiningConfig() {
	}

	@Id
	@GeneratedValue(strategy = IDENTITY)

	@Column(name = "id", unique = true, nullable = false)
	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@Column(name = "genre_id")
	public Integer getGenreId() {
		return genreId;
	}

	public void setGenreId(Integer genreId) {
		this.genreId = genreId;
	}

	@Column(name = "granularity")
	public Integer getGranularity() {
		return granularity;
	}

	public void setGranularity(Integer granularity) {
		this.granularity = granularity;
	}

	@Column(name = "threshold")
	public Integer getThreshold() {
		return threshold;
	}

	public void setThreshold(Integer threshold) {
		this.threshold = threshold;
	}

	@Column(name = "target_album_id")
	public Integer getTargetAlbumId() {
		return targetAlbumId;
	}

	public void setTargetAlbumId(Integer targetAlbumId) {
		this.targetAlbumId = targetAlbumId;
	}

}
