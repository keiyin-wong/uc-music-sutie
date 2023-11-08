#!/bin/bash

cd cfg

# main class name
BIN_NAME="java -Dinstance=music-suite-pricing-api -Xms128m -Xmx256m com.unified.music.pricing.App"

LIB_PATH=../lib
BIN_PATH=../bin


PATH=$JAVA_HOME/bin/:$PATH:../bin/:.:

CLASSPATH=$CLASSPATH:../cfg/:
for filename in `ls ../lib|grep jar`
do
        CLASSPATH=$CLASSPATH$LIB_PATH/$filename:
done
for filename in `ls ../bin|grep jar`
do
        CLASSPATH=$CLASSPATH$BIN_PATH/$filename:
done

CLASSPATH=$CLASSPATH.:


echo "****************"
echo $CLASSPATH
echo "****************"


export CLASSPATH

#while [ "a" != "b" ] ; do
        $BIN_NAME
#done

