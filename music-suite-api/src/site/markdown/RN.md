music-suite-api v1.1.0-SNAPSHOT
------------------------------------
- enhance PlaybackResource to support:
	- schedule 
	- recursive schedule
	- caller group
	- empty collection default album (by `sub.empty.collection.default.album` in `service_package_extension` )
	
	
music-suite-api v1.1.0-SNAPSHOT b2
------------------------------------
- optimised `PlaybackResource` by reduce query to DB
- enhance `CopyResouces` to able to forward request to another `music-suite-api` instance, with new configuration:
	```
	forward.copy.rbt=true  
	music-suite.url=http://MusicSuiteAppSvr1:18081/music-suite/
	```
	
music-suite-api v1.1.0-SNAPSHOT b3
----------------------------------------
- send channel and subtype to `music-suite-mediator` upon charging
- read new configuration `CMS_INTEGRATION` from `system_parameter` table to determined if shall query CMS for promotion campaign

music-suite-api v1.1.0-SNAPSHOT b4
----------------------------------------
- WIP
- ensure module able to compile with schema and `music-suite-profile-dao` changes

music-suite-api v1.1.0-SNAPSHOT b5
----------------------------------------
- support new parameter of 'setAsDefault` for content download


music-suite-api v1.1.0-SNAPSHOT b6
----------------------------------------
- content renewal stepdown, support both "next_day" and "immediate" mode
- bundle renewal stepdown, support both "next_day" and "immediate" mode
- keep charged failed download content/bundle when `KEEP_CHARGE_FAILED_CONTENT_AND_BUNDLE` set to true



music-suite-api v1.2.1
--------------------------
- upgrade `music-suite-profile-dao` to v1.2.0-SNAPSHOT
- upgrade `music-suite-entities` to v1.2.3-SNAPSHOT
- enhance to have `isOriginalPrice` indicator for audit, charging request, and notification request to ups-out-adapter
- minor code clean up


music-suite-api v1.2.2-SNAPSHOT
--------------------------------------
- fixes:
	- able to process and audit request properly when `music-suite-pricing-api` timeout or response HTTP 500
	- copy RBT log audit with copy flag and copy source when it involve auto subscription
		- use `pending_download`.`reserved_2` to keep copy source msisdn
	- to log download with sequence of action code 31, 41, 51 for subscriber with other service package id
	
	
music-suite-api v1.2.2-SNAPSHOT b2
----------------------------------------
- enhance to support 2 more configuration entries:
	- pricing-api.connect.timeout=5000
	- pricing-api.read.timeout=10000
	
music-suite-api v1.2.3
----------------------------------------
- merge changes from v1.2.2 from branch : https://uckltrac.unifiedcomms.com.my/svn/genericcomponent/music-suite/branches/development/app_src/music-suite-api-v1.2.1-kuwait-launch

music-suite-api v1.3.0
----------------------------------------
- support multiple content provider id range
- Artist update no longer need approval as only CM and admin can edit
- add recommendedOnly and offShelfOnly parameters for content filter
- add auto approval for trusted CP, untrusted CP and auto approve for CM on artist creation

music-suite-api v1.3.0 b2
----------------------------------------
- Performance enhancement on bundle renewal when validate and insert renewal

music-suite-api v1.4.0
---------------------------------
- dependency 
	- upgrade to Spring-Boot 2.6.x, Springfox 2.9.2, Swagger 1.6.7

- enhance with security setting in Swagger spec generated:
	- new configuration added:
		swagger.auth.include.basic-auth=false
		swagger.auth.include.api-key=false
		swagger.auth.include.bearer=true
- new configuration required for Spring-Boot upgrade:
	spring.mvc.pathmatch.matching-strategy = ANT_PATH_MATCHER
	spring.main.allow-circular-references = true
- old configuration changes from `spring.jersey.application-host` to `swagger.jaxrs.application-host`
- WIP:
	- fixing circular dependency among ProfileResources and ProfileExtensionResources
- PENDING
	- upgrade AspectJ to match Spring-Boot 2.6.x
	
music-suite-api v1.4.0
---------------------------------
- upgraded AspectJ from 1.8.2 to 1.9.7 (Spring-Boot managed)
- undo accidentally code removal from previous commit

## music-suite-api v1.4.1
- upgrade internal lib:
  	- `music-suite-entities` to v1.3.2
  	- `music-suite-profile-dao` to v1.3.1
	- `music-suite-core-dao` to v1.3.1
    - `music-suite-security-dao` v1.2.0
- Enhancements:
  - support `updateProfilePassword` and `getPasswordHistory`
 

## music-suite-api v1.4.1 b2
- upgrade to use latest `ups-rest-api-spec` v1.2.0
- upgrade to Spring Boot 2.7.13
- upgrade to `mariadb-java-client` v3.1.4 (override Spring Boot)

## music-suite-api v1.4.1 b3
- enhancement:
  - generate initial password and put into `extraParam.initialPassword` upon new subscription (`PackageExtensionResource.insertByServicePackageId`)

## music-suite-api v1.4.1 b4
- enhancement:
  - support reset password and put into `extraParam.newPassword` upon reset password (`ProfileResource.resetPassword`)

## music-suite-api v1.4.1 b5
- enhancement:
  - add `ProfileResource.requestResetProfilePassword` to send TAC to user before password reset
  - enhance `ProfileResource.updateProfilePassword` with TAC checking, and backdoor logic
- correction on `exception.properties`

## music-suite-api v1.4.1 b6
- bugs fix:
  - set playmode to sequential shall also reset default collection + greeting as default

## music-suite-api v1.4.1 b7
- enhancement
	- support new system parameter `DOWNLOAD_ALLOWED_FOR_NOT_ENABLED_PROFILE` to disallow download for not enabled profile

## music-suite-api v1.4.1 b8
- enhancement:
  - generate new password when password is not given upon insert new profile, 
    - PENDING: no notification for random generated password yet
  - reset password upon create new profile extension entry for existing profile

## music-suite-api v1.4.1 b9
- bugs fixed
  - when new profile created by subscription, password accidentally get encrypted twice

## music-suite-api v1.4.1 b10
- bugs fixed
  - `DOWNLOAD_ALLOWED_FOR_NOT_ENABLED_PROFILE` was reversed, correction made to make it match the parameter name

## music-suite-api v1.4.1 b11
- bugs fixed
  - duplicate audit when existing profile user resubscribe to service