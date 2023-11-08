package com.unified.music.batch.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

public class CustomStringUtils {
	private final SimpleDateFormat DB_DATE = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	
	// Can handle d/MM/yyyy and d/M/yyyy
	private final SimpleDateFormat INPUT_DATE_SLASH = new SimpleDateFormat("d/M/y");
	// Can handle d-MM-yyyy and d-M-yyyy
	private final SimpleDateFormat INPUT_DATE_HYPHEN = new SimpleDateFormat("d-M-y");
	// Can handle d/Aug/yyyy and d/august/yyyy
	private final SimpleDateFormat INPUT_DATE_SLASH_WORDING = new SimpleDateFormat("d/MMM/yyyy");
	// Can handle d-Aug-yyyy and d-august-yyyy
	private final SimpleDateFormat INPUT_DATE_SLASH_HYPHEN = new SimpleDateFormat("d-MMM-y");
	private List<SimpleDateFormat> possibleDateFormats = Arrays.asList(
			INPUT_DATE_SLASH, INPUT_DATE_HYPHEN, INPUT_DATE_SLASH_WORDING, INPUT_DATE_SLASH_HYPHEN);
	
	// Splits
	public static String[] splitStringByComma(String s){
		return s.split(",");
	}
	public static String[] splitStringByBackslash(String s){
		return s.split("\\\\");
	}
	public static String[] splitStringByPipe(String s){
		return s.split("\\|");
	}
	
	// Matches
	private static final Pattern ISRC = Pattern.compile("[\\w]+");
	private static final Pattern NON_ISRC = Pattern.compile("[^\\w]");
	private static final Pattern UPC = Pattern.compile("[0-9]+");
	private static final Pattern BACKSLASH = Pattern.compile("\\\\");
	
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
	private static String replaceWithSingleQuotes(String s) {
		return StringUtils.replace(s, "\"", "\'");
	}
	
	public static String wrapWithDoubleQuotes(String s) {
		// and also parse out double quotes to single quotes, if any
		return "\"" + replaceWithSingleQuotes(s) + "\"";
	}
	
	public static String removeIsrcSpecialCharacters(String s) {
		return NON_ISRC.matcher(s).replaceAll("");
	}
	
	// Converts
	public static String dateToString(Date date) {
		CustomStringUtils utils = new CustomStringUtils();
		return utils.dateToStringNonStatic(date);
	}
	
	// Date Handling
	public static String handleDateStringInputToDateStringForParameter(String inputDate) {
		Date parsedDate = handleDateStringInputToDate(inputDate);
		return dateToString(parsedDate);
	}
	
	public static String handleDateStringContentReleaseDateInputToStringForParameter(String releaseDate) {
		Date parsedDate = handleDateStringInputToDate(releaseDate);
		Date nowDateExcludeTime = getNewDateInstanceForYearMonthAndDayOnly();
		
		if(parsedDate.before(nowDateExcludeTime) || parsedDate.equals(nowDateExcludeTime)) {
			return dateToString(new Date());
		} else {
			return dateToString(parsedDate);	
		}
	}
	
	public static Date handleDateStringInputToDate(String date) {
		CustomStringUtils utils = new CustomStringUtils();
		return utils.handleDateStringInputToDateNonStatic(date);
	}
	
	private static Date getNewDateInstanceForYearMonthAndDayOnly() {
		Calendar now = Calendar.getInstance();
		Calendar holder = Calendar.getInstance();
		holder.clear();
		holder.set(now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
		return holder.getTime();
	}
	
	
	private String dateToStringNonStatic(Date date) {
		return DB_DATE.format(date);
	}
	
	private Date handleDateStringInputToDateNonStatic(String date) {
		
		for (SimpleDateFormat sdf : possibleDateFormats) {
			try {
				return sdf.parse(date);
			}
			catch(ParseException e) {
				// do nothing if fail parse other formats
			}
		}
		return new Date();
	}
}
