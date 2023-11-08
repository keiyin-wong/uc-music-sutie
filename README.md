## README

This is music-suite migrated from SVN without history. This is tip migration for v1.4.0-SNAPSHOT which first deplloyed on UNN Brunei. 

The original SVN repository is available at https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/.

### Modules migration source
- music-suite-api: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-api, rev 7278
- music-suite-call-api: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-call-api, rev 7105
- music-suite-entities: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/lib_src/music-suite-entities, rev 7298
- music-suite-core-dao: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/lib_src/music-suite-core-dao, rev 7086
- music-suite-profile-dao: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/lib_src/music-suite-profile-dao, rev 7084
- music-suite-security-dao: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/lib_src/music-suite-security-dao, rev 7087
- music-suite-api-client: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/lib_src/music-suite-api-client, rev 7126
- music-suite-ups-mediator: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-ups-mediator, rev 7122
- music-suite-ups-adapter: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-ups-adapter, rev 7171
- music-suite-daemon: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-daemon, rev 7108
- music-suite-album-miner: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-album-miner, rev 5183
- music-suite-dataminer: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-dataminer, rev 7300

### older modules not modified during v1.4.0

- music-suite-batch: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-batch, rev 6698
- music-suite-batch-misc: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-batch-misc, rev 6460
- music-suite-batch-profile: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-batch-profile, rev 6527
- music-suite-pricing-api: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-pricing-api, rev 6608
- music-suite-global-schedule-batch: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-global-schedule-batch, rev 6484
- music-suite-marketing-daemon: https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/trunk/app_src/music-suite-marketing-daemon, rev 6709 
### Not migrated
- ivr-dataminer
- music-suite-celcom-external-report
- celcom-prbt-report-generator
- music-suite-settlement-celcom
- music-suite-dsaa-file-generator

### TODO 
- enforcer plugin in parent pom.xml