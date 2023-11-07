music-suite-ups-mediator v1.1.0 b2
-------------------------------------
- add `musicSuiteChannelId`, `subType` to extra param when send to charging-adapter

music-suite-ups-mediator v1.1.0 b3
-------------------------------------
- change `musicSuiteChannelId` to `channelId`

music-suite-ups-mediator v1.1.1
-------------------------------------
- set `specialCode-zain-kuwait` as 9999 upon stepdown / smart charge


music-suite-mediator v1.1.2
------------------------------------
- merge changes from music-suite-mediator v1.0.0 R5
- support for configurable HTTP connection pool to music-suite-api
	- new config entry:
		http.client.max.connection=20
		http.client.connection.timeout=30000
		http.client.socket.timeout=60000
		http.client.connection.request.timeout=30000		
- revise dependency version to use the spring boot managed version
- remove dependency :
	- music-suite-api-client
- add new dependency : 
	- httpclient
	
music-suite-mediator v1.1.3
-------------------------------
- handle callback error (i.e. HTTP 500) from music-suite-api properly instead of re-consume ActiveMQ message

## music-suite-mediator v1.3.0-SNAPSHOT
- upgrade to Spring Boot 2.7.13
- upgrade `springfox-ui` to 2.9.2
- add 2 new entries into `application.properties`:
	```
	spring.mvc.pathmatch.matching-strategy = ANT_PATH_MATCHER
	spring.main.allow-circular-references = true
	```
 
## music-suite-mediator v1.3.0-SNAPSHOT b2
- standardize queue name to and from ups-charging-adapter