import com.unified.music.marketing.daemon.task.processProfile.ExtractedRequest;
import groovy.transform.Field;

// binded fieldSet, daemonMapper, logger

@Field long msisdn = Long.parseLong("6" + fieldSet.readString("msisdn")); // ensure msisdn in format of 601xxxxxxx
logger.info("Processing: {}", fieldSet);

ExtractedRequest request = new ExtractedRequest();
request.setMsisdn(msisdn);
request.setExpiry(new Date().plus(14));
request.setServicePackageId(1);

// TODO populate content Id, content Name, shortcut, language
populateContentIdContentNameChannelShortcutAndLanguage(request);

if(request.getContentId() == -1){
	logger.info("Not new user and not targeted migrant user, skip extract request: {}", msisdn);
	return null;
}



return request;


private void populateContentIdContentNameChannelShortcutAndLanguage(ExtractedRequest request){
    long contentId = -1;
    String contentName = "";
    int channel = -1;
    String shortcut = "";
    String url = "";
    String language = "";
    
    String shortcutPrefixXPAX = "*323*0*";
    String shortcutPrefixMigrant = "*323*9*";
    
    String urlXPAX = "cmt.celcom.com.my/freetrial";
    String urlMigrant = "cmt.celcom.com.my/freetrial-migrant";
    
    if(fieldSet.readString("service_type").equals("PREPAID")){
		language = "ms";
	}else{
		language = "en";
	}
    
    if(isNewUserMsisdn()){
		logger.info("msisdn:{} is new user", msisdn);
        shortcut = shortcutPrefixXPAX;
        channel = 8;
        url = urlXPAX;
        
        int age = getAge();
        String race = fieldSet.readString("race");        
        if(race == null || race.equals("") || age == -1){
            // default;
            contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_05"));
            contentName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_TITLE_05");
            shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_SHORTCUT_05") + "#";
        }else if(race.equalsIgnoreCase("Malay")){
            if(age >  30){
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_01"));
                contentName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_TITLE_01");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_SHORTCUT_01") + "#";
            }else{
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_02"));
                contentName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_TITLE_02");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_SHORTCUT_02") + "#";
            }
        }else{
            if(age > 30){
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_03"));
                contentName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_TITLE_03");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_SHORTCUT_03") + "#";
            }else{
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_04"));
                contentName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_TITLE_04");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_SHORTCUT_04") + "#";
            }
        }
    }else if(isMigrantUserMsisdn()){
        logger.info("msisdn:{} is migrant user", msisdn);
        shortcut = shortcutPrefixMigrant;
        channel = 9;
        url = urlMigrant;
        
        String nationality = fieldSet.readString("customer_nationality");
        switch(nationality){
            case "INDONESIA":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_01"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_01");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_01") + "#";
                language = "id";
                break;
            case "BANGLADESH":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_02"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_02");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_02") + "#";
                language = "id";
                break;
            case "CHINA":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_03"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_03");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_03") + "#";
                language = "zh";
                break;
            case "THAILAND":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_04"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_04");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_04") + "#";
                language = "th";
                break;
            case "MYANMAR":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_05"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_05");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_05") + "#";
                language = "my";
                break;
            case "INDIA":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_06"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_06");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_06") + "#";
                language = "ta"; // Tamil
                break;
            case "NEPAL":
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_07"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_07");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_07") + "#";
                language = "ne";
                break;
            default:
                contentId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_08"));
                contentName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_TITLE_08");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_SHORTCUT_08") + "#";
                break;
        }
    }else{
        logger.warn("msisdn:{} is neither new XPAX or migrant user", msisdn);
    }
    
    request.setChannelId(channel);
    request.setContentId(contentId);
    request.setRemark1(contentName);
    request.setRemark2(shortcut);
    request.setRemark3(language);
    request.setRemark4(url);
}

private boolean isNewUserMsisdn(){
	logger.debug("Checking new user promo...");
	if (!fieldSet.readString("status").equalsIgnoreCase("ACTIVE")) {
		logger.debug("invalid new user criteria. status:  {}", fieldSet.readString("status"))
		return false;
	}
	if (!fieldSet.readString("service_type").equalsIgnoreCase("PREPAID")) {
		logger.debug("invalid new user criteria. service_type:  {}", fieldSet.readString("service_type"))
		return false;
	}
	if (!fieldSet.readString("subscriber_type").equalsIgnoreCase("CELCOM CUSTOMER")) {
		logger.debug("invalid new user criteria. subscriber_type:  {}", fieldSet.readString("subscriber_type"))
		return false;
	}
	if (!fieldSet.readString("customer_nationality").equalsIgnoreCase("Malaysia")){
		logger.debug("invalid new user criteria. customer_nationality:  {}", fieldSet.readString("customer_nationality"))
		return false;
	}
	if (!fieldSet.readString("customer_id_type").equalsIgnoreCase("NEW NRIC")){
		logger.debug("invalid new user criteria. customer_id_type:  {}", fieldSet.readString("customer_id_type"))
		return false;
	}
	if (!fieldSet.readString("activation_type").equalsIgnoreCase("NEW")){
		logger.debug("invalid new user criteria. activation_type:  {}", fieldSet.readString("activation_type"))
		return false;
	}
	if ((!fieldSet.readString("product_name").toUpperCase().contains("XPAX"))){
		logger.debug("invalid new user criteria. product_name:  {}", fieldSet.readString("product_name"))
		return false;
	}

	return true;
}

private boolean isMigrantUserMsisdn(){
	logger.debug("Checking migrant promo...");
	if (!fieldSet.readString("status").equalsIgnoreCase("ACTIVE")){
		logger.debug("invalid migrant criteria. status: {}", fieldSet.readString("status"))
		return false;
	}
	if (!fieldSet.readString("service_type").equalsIgnoreCase("PREPAID")){
		logger.debug("invalid migrant criteria. service_type: {}", fieldSet.readString("service_type"))
		return false;
	}
	if (!fieldSet.readString("subscriber_type").equalsIgnoreCase("CELCOM CUSTOMER")){
		logger.debug("invalid migrant criteria. subscriber_type: {}", fieldSet.readString("subscriber_type"))
		return false;
	}
	if (fieldSet.readString("customer_nationality").equalsIgnoreCase("Malaysia")){
		logger.debug("invalid migrant criteria. customer_nationality: {}", fieldSet.readString("customer_nationality"))
		return false;
	}
	if (!fieldSet.readString("customer_id_type").equalsIgnoreCase("PASSPORT")){
		logger.debug("invalid migrant criteria. customer_id_type: {}", fieldSet.readString("customer_id_type"))
		return false;
	}
	if (!fieldSet.readString("citizenship").equalsIgnoreCase("Migrent")){
		logger.debug("invalid migrant criteria. citizenship: {}", fieldSet.readString("citizenship"))
		return false;
	}
	return true;
}

private int getAge(){
		String dob = fieldSet.readString("date_of_birth");
		Date dateBorn = null;
		try{
			dateBorn = Date.parse("yyyy-MM-dd HH:mm:ss", dob);
		}
		catch (Exception e){
			return -1;
		}
		int yearBorn = parseYear(dateBorn);
		
		Calendar now = Calendar.getInstance();
		now.add(Calendar.YEAR, - yearBorn);
		return parseYear(now.getTime());
}

private int parseYear(Date date) {
	Calendar calendar = Calendar.getInstance();
	calendar.setTime(date);
	return calendar.get(Calendar.YEAR);	
}