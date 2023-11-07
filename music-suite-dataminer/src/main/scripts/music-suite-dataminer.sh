#!/bin/bash

cd cfg

# main class name
BIN_NAME="-Xmx512m -Dinstance=UpsReport -Djava.util.logging.config.file=log4j.properties com.unified.batch.Main"

LIB_PATH=../lib
BIN_PATH=../bin
JAVA_HOME=/usr/local/jdk1.6.0_02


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

java $BIN_NAME
