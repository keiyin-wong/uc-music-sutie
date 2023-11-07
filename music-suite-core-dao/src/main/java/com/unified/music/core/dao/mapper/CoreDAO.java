package com.unified.music.core.dao.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CoreDAO {
	
	@Autowired
	private AdvertisementMapper advertisementMapper;

	@Autowired
	private AdvertisementServiceMapper advertisementServiceMapper;

	@Autowired
	private AlbumArtistMapper albumArtistMapper;

	@Autowired
	private AlbumChartItemMapper albumChartItemMapper;

	@Autowired
	private AlbumChartMapper albumChartMapper;

	@Autowired
	private AlbumChartTranslationMapper albumChartTranslationMapper;

	@Autowired
	private AlbumGenreMapper albumGenreMapper;

	@Autowired
	private AlbumMapper albumMapper;

	@Autowired
	private AlbumPictureMapper albumPictureMapper;

	@Autowired
	private AlbumTagMapper albumTagMapper;

	@Autowired
	private AlbumTranslationMapper albumTranslationMapper;

	@Autowired
	private ArtistChartItemMapper artistChartItemMapper;

	@Autowired
	private ArtistChartMapper artistChartMapper;

	@Autowired
	private ArtistChartTranslationMapper artistChartTranslationMapper;

	@Autowired
	private ArtistGenreMapper artistGenreMapper;

	@Autowired
	private ArtistMapper artistMapper;

	@Autowired
	private ArtistPictureMapper artistPictureMapper;

	@Autowired
	private ArtistTagMapper artistTagMapper;

	@Autowired
	private ArtistTranslationMapper artistTranslationMapper;

	@Autowired
	private BundleItemMapper bundleItemMapper;

	@Autowired
	private BundleListMapper bundleListMapper;

	@Autowired
	private BundleMapper bundleMapper;

	@Autowired
	private BundlePackageMapper bundlePackageMapper;

	@Autowired
	private BundlePictureMapper bundlePictureMapper;

	@Autowired
	private BundleTranslationMapper bundleTranslationMapper;

	@Autowired
	private ChannelMapper channelMapper;

	@Autowired
	private ContentAlbumMapper contentAlbumMapper;

	@Autowired
	private ContentArtistMapper contentArtistMapper;

	@Autowired
	private ContentChartItemMapper contentChartItemMapper;

	@Autowired
	private ContentChartMapper contentChartMapper;

	@Autowired
	private ContentChartTranslationMapper contentChartTranslationMapper;

	@Autowired
	private ContentGenreMapper contentGenreMapper;

	@Autowired
	private ContentMapper contentMapper;

	@Autowired
	private ContentPlaybackMapper contentPlaybackMapper;

	@Autowired
	private ContentPreviewMapper contentPreviewMapper;

	@Autowired
	private ContentProviderMapper contentProviderMapper;
	
	@Autowired
	private ContentProviderAdditionalIdRangeMapper contentProviderAdditionalIdRangeMapper;

	@Autowired
	private ContentProviderTranslationMapper contentProviderTranslationMapper;

	@Autowired
	private ContentServiceMapper contentServiceMapper;

	@Autowired
	private ContentServicePackageMapper contentServicePackageMapper;

	@Autowired
	private ContentStreamMapper contentStreamMapper;

	@Autowired
	private ContentTagMapper contentTagMapper;

	@Autowired
	private ContentTranslationMapper contentTranslationMapper;

	@Autowired
	private CuratedListOfBundlesMapper curatedListOfBundlesMapper;

	@Autowired
	private GenreMapper genreMapper;

	@Autowired
	private GenreTranslationMapper genreTranslationMapper;

	@Autowired
	private LanguageMapper languageMapper;

	@Autowired
	private PriceMapper priceMapper;

	@Autowired
	private RecordLabelMapper recordLabelMapper;

	@Autowired
	private RecordLabelTranslationMapper recordLabelTranslationMapper;

	@Autowired
	private ServiceMapper serviceMapper;

	@Autowired
	private SystemParameterMapper systemParameterMapper;
	
    @Autowired 
    private StepdownChargingSettingMapper stepdownChargingSettingMapper;

	@Autowired
	private TagMapper tagMapper;

	@Autowired
	private TagTranslationMapper tagTranslationMapper;

	public AdvertisementMapper getAdvertisementMapper() {
		return advertisementMapper;
	}

	public void setAdvertisementMapper(AdvertisementMapper advertisementMapper) {
		this.advertisementMapper = advertisementMapper;
	}

	public AdvertisementServiceMapper getAdvertisementServiceMapper() {
		return advertisementServiceMapper;
	}

	public void setAdvertisementServiceMapper(AdvertisementServiceMapper advertisementServiceMapper) {
		this.advertisementServiceMapper = advertisementServiceMapper;
	}

	public AlbumArtistMapper getAlbumArtistMapper() {
		return albumArtistMapper;
	}

	public void setAlbumArtistMapper(AlbumArtistMapper albumArtistMapper) {
		this.albumArtistMapper = albumArtistMapper;
	}

	public AlbumChartItemMapper getAlbumChartItemMapper() {
		return albumChartItemMapper;
	}

	public void setAlbumChartItemMapper(AlbumChartItemMapper albumChartItemMapper) {
		this.albumChartItemMapper = albumChartItemMapper;
	}

	public AlbumChartMapper getAlbumChartMapper() {
		return albumChartMapper;
	}

	public void setAlbumChartMapper(AlbumChartMapper albumChartMapper) {
		this.albumChartMapper = albumChartMapper;
	}

	public AlbumChartTranslationMapper getAlbumChartTranslationMapper() {
		return albumChartTranslationMapper;
	}

	public void setAlbumChartTranslationMapper(AlbumChartTranslationMapper albumChartTranslationMapper) {
		this.albumChartTranslationMapper = albumChartTranslationMapper;
	}

	public AlbumGenreMapper getAlbumGenreMapper() {
		return albumGenreMapper;
	}

	public void setAlbumGenreMapper(AlbumGenreMapper albumGenreMapper) {
		this.albumGenreMapper = albumGenreMapper;
	}

	public AlbumMapper getAlbumMapper() {
		return albumMapper;
	}

	public void setAlbumMapper(AlbumMapper albumMapper) {
		this.albumMapper = albumMapper;
	}

	public AlbumPictureMapper getAlbumPictureMapper() {
		return albumPictureMapper;
	}

	public void setAlbumPictureMapper(AlbumPictureMapper albumPictureMapper) {
		this.albumPictureMapper = albumPictureMapper;
	}

	public AlbumTagMapper getAlbumTagMapper() {
		return albumTagMapper;
	}

	public void setAlbumTagMapper(AlbumTagMapper albumTagMapper) {
		this.albumTagMapper = albumTagMapper;
	}

	public AlbumTranslationMapper getAlbumTranslationMapper() {
		return albumTranslationMapper;
	}

	public void setAlbumTranslationMapper(AlbumTranslationMapper albumTranslationMapper) {
		this.albumTranslationMapper = albumTranslationMapper;
	}

	public ArtistChartItemMapper getArtistChartItemMapper() {
		return artistChartItemMapper;
	}

	public void setArtistChartItemMapper(ArtistChartItemMapper artistChartItemMapper) {
		this.artistChartItemMapper = artistChartItemMapper;
	}

	public ArtistChartMapper getArtistChartMapper() {
		return artistChartMapper;
	}

	public void setArtistChartMapper(ArtistChartMapper artistChartMapper) {
		this.artistChartMapper = artistChartMapper;
	}

	public ArtistChartTranslationMapper getArtistChartTranslationMapper() {
		return artistChartTranslationMapper;
	}

	public void setArtistChartTranslationMapper(ArtistChartTranslationMapper artistChartTranslationMapper) {
		this.artistChartTranslationMapper = artistChartTranslationMapper;
	}

	public ArtistGenreMapper getArtistGenreMapper() {
		return artistGenreMapper;
	}

	public void setArtistGenreMapper(ArtistGenreMapper artistGenreMapper) {
		this.artistGenreMapper = artistGenreMapper;
	}

	public ArtistMapper getArtistMapper() {
		return artistMapper;
	}

	public void setArtistMapper(ArtistMapper artistMapper) {
		this.artistMapper = artistMapper;
	}

	public ArtistPictureMapper getArtistPictureMapper() {
		return artistPictureMapper;
	}

	public void setArtistPictureMapper(ArtistPictureMapper artistPictureMapper) {
		this.artistPictureMapper = artistPictureMapper;
	}

	public ArtistTagMapper getArtistTagMapper() {
		return artistTagMapper;
	}

	public void setArtistTagMapper(ArtistTagMapper artistTagMapper) {
		this.artistTagMapper = artistTagMapper;
	}

	public ArtistTranslationMapper getArtistTranslationMapper() {
		return artistTranslationMapper;
	}

	public void setArtistTranslationMapper(ArtistTranslationMapper artistTranslationMapper) {
		this.artistTranslationMapper = artistTranslationMapper;
	}

	public BundleItemMapper getBundleItemMapper() {
		return bundleItemMapper;
	}

	public void setBundleItemMapper(BundleItemMapper bundleItemMapper) {
		this.bundleItemMapper = bundleItemMapper;
	}

	public BundleListMapper getBundleListMapper() {
		return bundleListMapper;
	}

	public void setBundleListMapper(BundleListMapper bundleListMapper) {
		this.bundleListMapper = bundleListMapper;
	}

	public BundleMapper getBundleMapper() {
		return bundleMapper;
	}

	public void setBundleMapper(BundleMapper bundleMapper) {
		this.bundleMapper = bundleMapper;
	}

	public BundlePackageMapper getBundlePackageMapper() {
		return bundlePackageMapper;
	}

	public void setBundlePackageMapper(BundlePackageMapper bundlePackageMapper) {
		this.bundlePackageMapper = bundlePackageMapper;
	}

	public BundlePictureMapper getBundlePictureMapper() {
		return bundlePictureMapper;
	}

	public void setBundlePictureMapper(BundlePictureMapper bundlePictureMapper) {
		this.bundlePictureMapper = bundlePictureMapper;
	}

	public BundleTranslationMapper getBundleTranslationMapper() {
		return bundleTranslationMapper;
	}

	public void setBundleTranslationMapper(BundleTranslationMapper bundleTranslationMapper) {
		this.bundleTranslationMapper = bundleTranslationMapper;
	}

	public ChannelMapper getChannelMapper() {
		return channelMapper;
	}

	public void setChannelMapper(ChannelMapper channelMapper) {
		this.channelMapper = channelMapper;
	}

	public ContentAlbumMapper getContentAlbumMapper() {
		return contentAlbumMapper;
	}

	public void setContentAlbumMapper(ContentAlbumMapper contentAlbumMapper) {
		this.contentAlbumMapper = contentAlbumMapper;
	}

	public ContentArtistMapper getContentArtistMapper() {
		return contentArtistMapper;
	}

	public void setContentArtistMapper(ContentArtistMapper contentArtistMapper) {
		this.contentArtistMapper = contentArtistMapper;
	}

	public ContentChartItemMapper getContentChartItemMapper() {
		return contentChartItemMapper;
	}

	public void setContentChartItemMapper(ContentChartItemMapper contentChartItemMapper) {
		this.contentChartItemMapper = contentChartItemMapper;
	}

	public ContentChartMapper getContentChartMapper() {
		return contentChartMapper;
	}

	public void setContentChartMapper(ContentChartMapper contentChartMapper) {
		this.contentChartMapper = contentChartMapper;
	}

	public ContentChartTranslationMapper getContentChartTranslationMapper() {
		return contentChartTranslationMapper;
	}

	public void setContentChartTranslationMapper(ContentChartTranslationMapper contentChartTranslationMapper) {
		this.contentChartTranslationMapper = contentChartTranslationMapper;
	}

	public ContentGenreMapper getContentGenreMapper() {
		return contentGenreMapper;
	}

	public void setContentGenreMapper(ContentGenreMapper contentGenreMapper) {
		this.contentGenreMapper = contentGenreMapper;
	}

	public ContentMapper getContentMapper() {
		return contentMapper;
	}

	public void setContentMapper(ContentMapper contentMapper) {
		this.contentMapper = contentMapper;
	}

	public ContentPlaybackMapper getContentPlaybackMapper() {
		return contentPlaybackMapper;
	}

	public void setContentPlaybackMapper(ContentPlaybackMapper contentPlaybackMapper) {
		this.contentPlaybackMapper = contentPlaybackMapper;
	}

	public ContentPreviewMapper getContentPreviewMapper() {
		return contentPreviewMapper;
	}

	public void setContentPreviewMapper(ContentPreviewMapper contentPreviewMapper) {
		this.contentPreviewMapper = contentPreviewMapper;
	}

	public ContentProviderMapper getContentProviderMapper() {
		return contentProviderMapper;
	}

	public void setContentProviderMapper(ContentProviderMapper contentProviderMapper) {
		this.contentProviderMapper = contentProviderMapper;
	}
	
	public ContentProviderAdditionalIdRangeMapper getContentProviderAdditionalIdRangeMapper() {
		return contentProviderAdditionalIdRangeMapper;
	}

	public void setContentProviderAdditionalIdRangeMapper(ContentProviderAdditionalIdRangeMapper contentProviderAdditionalIdRangeMapper) {
		this.contentProviderAdditionalIdRangeMapper = contentProviderAdditionalIdRangeMapper;
	}

	public ContentProviderTranslationMapper getContentProviderTranslationMapper() {
		return contentProviderTranslationMapper;
	}

	public void setContentProviderTranslationMapper(ContentProviderTranslationMapper contentProviderTranslationMapper) {
		this.contentProviderTranslationMapper = contentProviderTranslationMapper;
	}

	public ContentServiceMapper getContentServiceMapper() {
		return contentServiceMapper;
	}

	public void setContentServiceMapper(ContentServiceMapper contentServiceMapper) {
		this.contentServiceMapper = contentServiceMapper;
	}

	public ContentServicePackageMapper getContentServicePackageMapper() {
		return contentServicePackageMapper;
	}

	public void setContentServicePackageMapper(ContentServicePackageMapper contentServicePackageMapper) {
		this.contentServicePackageMapper = contentServicePackageMapper;
	}

	public ContentStreamMapper getContentStreamMapper() {
		return contentStreamMapper;
	}

	public void setContentStreamMapper(ContentStreamMapper contentStreamMapper) {
		this.contentStreamMapper = contentStreamMapper;
	}

	public ContentTagMapper getContentTagMapper() {
		return contentTagMapper;
	}

	public void setContentTagMapper(ContentTagMapper contentTagMapper) {
		this.contentTagMapper = contentTagMapper;
	}

	public ContentTranslationMapper getContentTranslationMapper() {
		return contentTranslationMapper;
	}

	public void setContentTranslationMapper(ContentTranslationMapper contentTranslationMapper) {
		this.contentTranslationMapper = contentTranslationMapper;
	}

	public CuratedListOfBundlesMapper getCuratedListOfBundlesMapper() {
		return curatedListOfBundlesMapper;
	}

	public void setCuratedListOfBundlesMapper(CuratedListOfBundlesMapper curatedListOfBundlesMapper) {
		this.curatedListOfBundlesMapper = curatedListOfBundlesMapper;
	}

	public GenreMapper getGenreMapper() {
		return genreMapper;
	}

	public void setGenreMapper(GenreMapper genreMapper) {
		this.genreMapper = genreMapper;
	}

	public GenreTranslationMapper getGenreTranslationMapper() {
		return genreTranslationMapper;
	}

	public void setGenreTranslationMapper(GenreTranslationMapper genreTranslationMapper) {
		this.genreTranslationMapper = genreTranslationMapper;
	}

	public LanguageMapper getLanguageMapper() {
		return languageMapper;
	}

	public void setLanguageMapper(LanguageMapper languageMapper) {
		this.languageMapper = languageMapper;
	}

	public PriceMapper getPriceMapper() {
		return priceMapper;
	}

	public void setPriceMapper(PriceMapper priceMapper) {
		this.priceMapper = priceMapper;
	}

	public RecordLabelMapper getRecordLabelMapper() {
		return recordLabelMapper;
	}

	public void setRecordLabelMapper(RecordLabelMapper recordLabelMapper) {
		this.recordLabelMapper = recordLabelMapper;
	}

	public RecordLabelTranslationMapper getRecordLabelTranslationMapper() {
		return recordLabelTranslationMapper;
	}

	public void setRecordLabelTranslationMapper(RecordLabelTranslationMapper recordLabelTranslationMapper) {
		this.recordLabelTranslationMapper = recordLabelTranslationMapper;
	}

	public ServiceMapper getServiceMapper() {
		return serviceMapper;
	}

	public void setServiceMapper(ServiceMapper serviceMapper) {
		this.serviceMapper = serviceMapper;
	}

	public SystemParameterMapper getSystemParameterMapper() {
		return systemParameterMapper;
	}

	public void setSystemParameterMapper(SystemParameterMapper systemParameterMapper) {
		this.systemParameterMapper = systemParameterMapper;
	}

	public StepdownChargingSettingMapper getStepdownChargingSettingMapper() {
		return stepdownChargingSettingMapper;
	}

	public void setStepdownChargingSettingMapper(StepdownChargingSettingMapper stepdownChargingSettingMapper) {
		this.stepdownChargingSettingMapper = stepdownChargingSettingMapper;
	}

	public TagMapper getTagMapper() {
		return tagMapper;
	}

	public void setTagMapper(TagMapper tagMapper) {
		this.tagMapper = tagMapper;
	}

	public TagTranslationMapper getTagTranslationMapper() {
		return tagTranslationMapper;
	}

	public void setTagTranslationMapper(TagTranslationMapper tagTranslationMapper) {
		this.tagTranslationMapper = tagTranslationMapper;
	}
}
