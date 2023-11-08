package com.unified.music.batch.task.uploadcontent;

import java.io.File;

import com.unified.music.batch.utils.FileOperationUtils;

/**
 * For upload content only.
 * @author ym_low
 *
 */
public enum UploadFile {
	ALBUM_IMAGE {
		@Override
		public File getDirectory(UploadContentRequest req) {
			return FileOperationUtils.getArtistOrAlbumDirectoryPath(req);
		}

		@Override
		public String getFileName(UploadContentRequest req) {
			return req.getAlbumImageName();
		}
	},
	ARTIST_IMAGE {
		@Override
		public File getDirectory(UploadContentRequest req) {
			return FileOperationUtils.getArtistOrAlbumDirectoryPath(req);
		}

		@Override
		public String getFileName(UploadContentRequest req) {
			 return req.getArtistImageName();
		}
	},
	CONTENT_PLAYBACK_TEMP {
		@Override
		public File getDirectory(UploadContentRequest req) {
			return FileOperationUtils.getContentPlaybackDirectoryPath(req);
		}

		@Override
		public String getFileName(UploadContentRequest req) {
			return req.getContentFileName();
		}
	},
	CONTENT_WEB_PREVIEW_TEMP {
		@Override
		public File getDirectory(UploadContentRequest req) {
			return FileOperationUtils.getContentWebPreviewDirectoryPath(req);
		}

		@Override
		public String getFileName(UploadContentRequest req) {
			return req.getPreviewFileName();
		}
	},
	CONTENT_IVR_PREVIEW_TEMP {
		@Override
		public File getDirectory(UploadContentRequest req) {
			return FileOperationUtils.getContentIvrPreviewDirectoryPath(req);
		}

		@Override
		public String getFileName(UploadContentRequest req) {
			return req.getIvrFileName();
		}
	},
	
	;
	
	public abstract String getFileName(UploadContentRequest req); 
	public abstract File getDirectory(UploadContentRequest req);
}
