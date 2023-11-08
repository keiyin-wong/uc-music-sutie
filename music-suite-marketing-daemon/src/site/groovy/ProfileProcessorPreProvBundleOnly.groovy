import com.unified.music.marketing.daemon.task.processProfile.ExtractedRequest;
import groovy.transform.Field;

// binded fieldSet, daemonMapper, logger

@Field long msisdn = Long.parseLong("6" + fieldSet.readString("msisdn")); // ensure msisdn in format of 601xxxxxxx
logger.info("Processing: {}", fieldSet);

ExtractedRequest request = new ExtractedRequest();
request.setMsisdn(msisdn);
request.setExpiry(new Date().plus(14));
request.setServicePackageId(1);

// TODO populate content Id, content Name, shortcut
populateBundleIdBundleNameChannelAndShortcut(request);

if(request.getBundleId() == -1){
    logger.info("Not new user and not targeted migrant user, skip extract request: {}", msisdn);
    return null;
}

if(fieldSet.readString("service_type").equals("PREPAID")){
    request.setRemark3("ms");
}else{
    request.setRemark3("en");
}

return request;


private void populateBundleIdBundleNameChannelAndShortcut(ExtractedRequest request){
    long bundleId = -1;
    String bundleName = "";
    int channel = -1;
    String shortcut = "";
    String url = "";
    
    String shortcutPrefixXPAX = "*323*0*";
    String shortcutPrefixMigrant = "*323*9*";
    
    String urlXPAX = "https://cmt.celcom.com.my/explore/promotions/campaign/info/170/26";
    String urlMigrant = "https://cmt.celcom.com.my/explore/promotions/campaign/info/171/27";
    
    if(isNewUserMsisdn()){
        String billingSubId = fieldSet.readString("billing_subscriber_id");  
        
        if("manual-extraction".equals(billingSubId)){
            channel = 13;   
            logger.info("msisdn:{} is existing Celcom user", msisdn);
        }else{
            channel = 8;        
            logger.info("msisdn:{} is new user", msisdn);
        }
        shortcut = shortcutPrefixXPAX;        
        url = urlXPAX;
        
        int age = getAge();
        String race = fieldSet.readString("race");        
        if(race == null || race.equals("") || age == -1){
            // default;
            bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_05"));
            bundleName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_TITLE_05");
            shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_SHORTCUT_05") + "#";
        }else if(race.equalsIgnoreCase("Malay")){
            if(age >  30){
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_01"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_TITLE_01");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_SHORTCUT_01") + "#";
            }else{
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_02"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_TITLE_02");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_SHORTCUT_02") + "#";
            }
        }else{
            if(age > 30){
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_03"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_TITLE_03");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_SHORTCUT_03") + "#";
            }else{
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_04"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_TITLE_04");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_XPAX_TRACK_BUNDLE_SHORTCUT_04") + "#";
            }
        }
    }else if(isMigrantUserMsisdn()){
        String billingSubId = fieldSet.readString("billing_subscriber_id");  
        
        if("manual-extraction".equals(billingSubId)){
            channel = 14;   
            logger.info("msisdn:{} is existing Celcom migrant user", msisdn);
        }else{
            channel = 9;        
            logger.info("msisdn:{} is new migrant user", msisdn);
        }
        
        shortcut = shortcutPrefixMigrant;
        url = urlMigrant;
        
        String nationality = fieldSet.readString("customer_nationality");
        switch(nationality){
            case "INDONESIA":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_01"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_01");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_01") + "#";
                break;
            case "BANGLADESH":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_02"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_02");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_02") + "#";
                break;
            case "CHINA":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_03"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_03");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_03") + "#";
                break;
            case "THAILAND":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_04"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_04");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_04") + "#";
                break;
            case "MYANMAR":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_05"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_05");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_05") + "#";
                break;
            case "INDIA":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_06"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_06");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_06") + "#";
                break;
            case "NEPAL":
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_07"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_07");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_07") + "#";
                break;
            default:
                bundleId = Long.parseLong(daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_08"));
                bundleName = daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_TITLE_08");
                shortcut = shortcut + daemonMapper.getSystemParaValue("PROMO_MIGRANT_TRACK_BUNDLE_SHORTCUT_08") + "#";
                break;
        }
    }else{
        logger.warn("msisdn:{} is neither new XPAX or migrant user", msisdn);
    }
    
    request.setChannelId(channel);
    request.setBundleId(bundleId);
    request.setRemark1(bundleName);
    request.setRemark2(shortcut);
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
    if (!fieldSet.readString("customer_nationality").equalsIgnoreCase("Malaysia") && !fieldSet.readString("customer_id_type").equalsIgnoreCase("NEW NRIC")){
        logger.debug("invalid new user criteria. customer_nationality:  {}, customer_id_type. {}", 
            fieldSet.readString("customer_nationality"), fieldSet.readString("customer_id_type"))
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