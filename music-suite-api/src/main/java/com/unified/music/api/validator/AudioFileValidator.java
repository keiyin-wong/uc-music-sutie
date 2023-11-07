package com.unified.music.api.validator;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.error.UnsupportedAudioFileChannelException;
import com.unified.music.api.exception.error.UnsupportedAudioFileEncodingException;
import com.unified.music.api.exception.error.UnsupportedAudioFileFrameRateSizeException;

/**
 * Created by cz_low on 22nd May 2020.
 */
public class AudioFileValidator {

	public static AudioFormat validateAudioFileFrameRateAndEncodingAndChannel(
			String tempFileNameWithType,
			String fileName,
			File tempPreviewFile
			) throws UnsupportedAudioFileException, IOException, ApiException  {
		
		int supportedAudioFrameRate = MusicSuiteConstants.SUPPORTED_AUDIO_FRAME_RATE;
		int supportedAudioChannel = MusicSuiteConstants.SUPPORTED_AUDIO_CHANNEL;
		List<String> supportedAudioEncodings = MusicSuiteConstants.SUPPORTED_AUDIO_ENCODING_TYPE_LIST;
		
		// These streams were used so that the AudioInputStream can be properly closed
		// in order to delete the uploaded temporary files
		FileInputStream fis = new FileInputStream(tempPreviewFile);
		BufferedInputStream bis = new BufferedInputStream(fis);
		AudioInputStream stream = AudioSystem.getAudioInputStream(bis);
		
		AudioFormat baseFormat = stream.getFormat();
		stream.close();
		bis.close();
		fis.close();
		
		// Validate frame rate
		if (baseFormat.getFrameRate() != supportedAudioFrameRate) {
			throw new UnsupportedAudioFileFrameRateSizeException()
			.set(ApiException.Metadata.FILE_NAME, fileName)
			.set(ApiException.Metadata.VALUE, baseFormat.getFrameRate())
			.set(ApiException.Metadata.VALID_VALUES, supportedAudioFrameRate);
		}
		// Validate channel
		if (baseFormat.getChannels() != supportedAudioChannel) {
			throw new UnsupportedAudioFileChannelException()
			.set(ApiException.Metadata.FILE_NAME, fileName)
			.set(ApiException.Metadata.VALUE, baseFormat.getChannels() == 1 ? "MONO" : "STEREO")
			.set(ApiException.Metadata.VALID_VALUES, supportedAudioChannel == 1 ? "MONO" : "STEREO");
		}
		// Validate encoding scheme
		boolean diffAudioEncoding = true;
		for (String encoding : supportedAudioEncodings) {
			if (encoding.equals(baseFormat.getEncoding().toString())) {
				diffAudioEncoding = false;
			}
		}
		if (diffAudioEncoding) {
			throw new UnsupportedAudioFileEncodingException()
			.set(ApiException.Metadata.FILE_NAME, fileName)
			.set(ApiException.Metadata.VALUE, baseFormat.getEncoding())
			.set(ApiException.Metadata.VALID_VALUES, supportedAudioEncodings.toString());
		}
		return baseFormat;
	}
}
