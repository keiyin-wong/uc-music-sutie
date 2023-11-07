## music-suite-api v1.3.0-SNAPSHOT
- upgrade to Spring Boot 2.7.13
- upgrade `mybatis-spring-boot-starter` to 2.3.1
- upgrade `mariadb-java-client` to 3.1.4
- upgrade `swagger` to 1.6.11
- upgrade internal library:
	- `music-suite-entities` to 1.3.3-SNAPSHOT
	- `music-suite-core-dao` to 1.3.2-SNAPSHOT
	- `music-suite-profile-dao` to 1.3.2-SNAPSHOT
	- `ups-common` to 1.3.2-SNAPSHOT
- add 4 new entries into `application.properties`:
    ```
	spring.jpa.open-in-view=false
	spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration
	spring.mvc.pathmatch.matching-strategy = ANT_PATH_MATCHER
	spring.main.allow-circular-references = true
    ```


music-suite-api v1.2.2-SNAPSHOT
-------------------------------------
- read default service package id to use from `music-suite.copy.service.package.id`

music-suite-api v1.2.1-SNAPSHOT
-------------------------------------
- add new configuration entries of `music-suite.copy.auto.subscribe` to configure auto subscribe parameter upon copy RBT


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
	
music-suite-call-api v1.1.0-SNAPSHOT
--------------------------------------------
- branch from music-suite-api v1.1.0-SNAPSHOT b2 revision 5100
- removed dependency and code that is not relevant to playback related code
- remove keymap & reverse playback method from PlaybackResources