package com.unified.music.api.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.core.dao.mapper.*;

@Component
public class CoreRepository {
	
	@Autowired
	public AdvertisementMapper advertisementMapper;

	@Autowired
	public AdvertisementServiceMapper advertisementServiceMapper;

	@Autowired
	public AlbumArtistMapper albumArtistMapper;

	@Autowired
	public AlbumChartItemMapper albumChartItemMapper;

	@Autowired
	public AlbumChartMapper albumChartMapper;

	@Autowired
	public AlbumChartTranslationMapper albumChartTranslationMapper;

	@Autowired
	public AlbumGenreMapper albumGenreMapper;

	@Autowired
	public AlbumMapper albumMapper;

	@Autowired
	public AlbumPictureMapper albumPictureMapper;

	@Autowired
	public AlbumTagMapper albumTagMapper;

	@Autowired
	public AlbumTranslationMapper albumTranslationMapper;

	@Autowired
	public ArtistChartItemMapper artistChartItemMapper;

	@Autowired
	public ArtistChartMapper artistChartMapper;

	@Autowired
	public ArtistChartTranslationMapper artistChartTranslationMapper;

	@Autowired
	public ArtistGenreMapper artistGenreMapper;

	@Autowired
	public ArtistMapper artistMapper;

	@Autowired
	public ArtistPictureMapper artistPictureMapper;

	@Autowired
	public ArtistTagMapper artistTagMapper;

	@Autowired
	public ArtistTranslationMapper artistTranslationMapper;

	@Autowired
	public BundleItemMapper bundleItemMapper;

	@Autowired
	public BundleListMapper bundleListMapper;

	@Autowired
	public BundleMapper bundleMapper;

	@Autowired
	public BundlePackageMapper bundlePackageMapper;

	@Autowired
	public BundlePictureMapper bundlePictureMapper;

	@Autowired
	public BundleTranslationMapper bundleTranslationMapper;

	@Autowired
	public ChannelMapper channelMapper;

	@Autowired
	public ContentAlbumMapper contentAlbumMapper;

	@Autowired
	public ContentArtistMapper contentArtistMapper;

	@Autowired
	public ContentChartItemMapper contentChartItemMapper;

	@Autowired
	public ContentChartMapper contentChartMapper;

	@Autowired
	public ContentChartTranslationMapper contentChartTranslationMapper;

	@Autowired
	public ContentGenreMapper contentGenreMapper;

	@Autowired
	public ContentMapper contentMapper;

	@Autowired
	public ContentPlaybackMapper contentPlaybackMapper;

	@Autowired
	public ContentPreviewMapper contentPreviewMapper;

	@Autowired
	public ContentProviderMapper contentProviderMapper;

	@Autowired
	public ContentProviderTranslationMapper contentProviderTranslationMapper;

	@Autowired
	public ContentServiceMapper contentServiceMapper;

	@Autowired
	public ContentServicePackageMapper contentServicePackageMapper;

	@Autowired
	public ContentStreamMapper contentStreamMapper;

	@Autowired
	public ContentTagMapper contentTagMapper;

	@Autowired
	public ContentTranslationMapper contentTranslationMapper;

	@Autowired
	public CuratedListOfBundlesMapper curatedListOfBundlesMapper;

	@Autowired
	public GenreMapper genreMapper;

	@Autowired
	public GenreTranslationMapper genreTranslationMapper;

	@Autowired
	public LanguageMapper languageMapper;

	@Autowired
	public PriceMapper priceMapper;

	@Autowired
	public RecordLabelMapper recordLabelMapper;

	@Autowired
	public RecordLabelTranslationMapper recordLabelTranslationMapper;

	@Autowired
	public ServiceMapper serviceMapper;

	@Autowired
	public SystemParameterMapper systemParameterMapper;

	@Autowired
	public TagMapper tagMapper;

	@Autowired
	public TagTranslationMapper tagTranslationMapper;
}
