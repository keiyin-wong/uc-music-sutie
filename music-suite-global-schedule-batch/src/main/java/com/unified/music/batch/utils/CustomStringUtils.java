package com.unified.music.batch.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Pattern;

public class CustomStringUtils {
	private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	// Splits
	private static final Pattern COMMA = Pattern.compile(",");
	private static final Pattern BACKSLASH = Pattern.compile("\\\\");
	private static final Pattern PIPE = Pattern.compile("\\|");
	public static String[] splitStringByComma(String s){
		return COMMA.split(s);
	}
	public static String[] splitStringByBackslash(String s){
		return BACKSLASH.split(s);
	}
	public static String[] splitStringByPipe(String s){
		return PIPE.split(s);
	}
	
	// Matches
	private static final Pattern ISRC = Pattern.compile("[\\w]+");
	private static final Pattern UPC = Pattern.compile("[0-9]+");
	
	public static boolean isISRC(String s) {
		return ISRC.matcher(s).matches();
	}
	public static boolean isUPC(String s) {
		return UPC.matcher(s).matches();
	}
	public static boolean isBackSlash(String s) {
		return BACKSLASH.matcher(s).matches();
	}
	
	// Wrappers
	private static final Pattern DOUBLE_QUOTES = Pattern.compile("\"");
	public static String replaceWithSingleQuotes(String s) {
		return DOUBLE_QUOTES.matcher(s).replaceAll("\'");
	}
	
	public static String wrapWithDoubleQuotes(String s) {
		// and also parse out double quotes to single quotes, if any
		return "\"" + replaceWithSingleQuotes(s) + "\"";
	}
	
	// Converts
	public static String dateToString(Date date) {
		return sdf.format(date);
	}
}
