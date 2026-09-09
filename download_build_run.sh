# download_build_run.sh
# Author: Shuichiro Endo

#!/bin/bash

set -eu

TMP_PPLUSVIEWER_DIR=/tmp/pplusviewer

# https://jdk.java.net/26/
OPENJDK_DOWNLOAD_URL=https://download.java.net/java/GA/jdk26.0.2.1/3b8e6c7ec6274148a7aa15e7e7dfb53c/1/GPL/openjdk-26.0.2.1_linux-x64_bin.tar.gz
OPENJDK_FILENAME=openjdk.tar.gz
OPENJDK_DIR=$TMP_PPLUSVIEWER_DIR/jdk-26.0.2.1
OPENJDK_FILE_PATH=$TMP_PPLUSVIEWER_DIR/$OPENJDK_FILENAME
OPENJDK_BIN_DIR=$OPENJDK_DIR/bin

# https://openjfx.io/openjfx-docs/
# https://gluonhq.com/products/javafx/
OPENJFX_DOWNLOAD_URL=https://download2.gluonhq.com/openjfx/26.0.2/openjfx-26.0.2_linux-x64_bin-sdk.zip
OPENJFX_FILENAME=openjfx.zip
OPENJFX_FILE_PATH=$TMP_PPLUSVIEWER_DIR/$OPENJFX_FILENAME
OPENJFX_DIR=$TMP_PPLUSVIEWER_DIR/javafx-sdk-26.0.2
OPENJFX_LIB_DIR=$OPENJFX_DIR/lib

# https://github.com/shuichiro-endo/pplusviewer
PPLUSVIEWER_DOWNLOAD_URL=https://github.com/shuichiro-endo/pplusviewer/archive/refs/heads/master.zip
PPLUSVIEWER_FILENAME=pplusviewer.zip
PPLUSVIEWER_FILE_PATH=$TMP_PPLUSVIEWER_DIR/$PPLUSVIEWER_FILENAME
PPLUSVIEWER_DIR=$TMP_PPLUSVIEWER_DIR/pplusviewer-master
PPLUSVIEWER_BUILD_PATH=$PPLUSVIEWER_DIR/src/UTF8_LF


# make /tmp/pplusviewer directory
if [ ! -d $TMP_PPLUSVIEWER_DIR ]; then
    mkdir $TMP_PPLUSVIEWER_DIR
fi

cd $TMP_PPLUSVIEWER_DIR


# download openjdk
if [ ! -d $OPENJDK_DIR ]; then
    wget -P $TMP_PPLUSVIEWER_DIR -O $OPENJDK_FILENAME $OPENJDK_DOWNLOAD_URL

    if [ ! -e $OPENJDK_FILE_PATH ]; then
        echo "$OPENJDK_FILE_PATH not found"
        exit
    fi

    tar -zxvf $OPENJDK_FILE_PATH -C $TMP_PPLUSVIEWER_DIR

    if [ ! -d $OPENJDK_DIR ]; then
        echo "$OPENJDK_DIR not found"
        exit
    fi

    PATH=$OPENJDK_BIN_DIR:$PATH

    echo "PATH=$PATH"
    echo ""

    java --version
    echo ""
else
    PATH=$OPENJDK_BIN_DIR:$PATH

    echo "PATH=$PATH"
    echo ""

    java --version
    echo ""
fi


# download openjfx
if [ ! -d $OPENJFX_DIR ]; then
    wget -P $TMP_PPLUSVIEWER_DIR -O $OPENJFX_FILENAME $OPENJFX_DOWNLOAD_URL

    if [ ! -e $OPENJFX_FILE_PATH ]; then
        echo "$OPENJFX_FILE_PATH not found"
        exit
    fi

    unzip $OPENJFX_FILE_PATH -d $TMP_PPLUSVIEWER_DIR

    if [ ! -d $OPENJFX_DIR ]; then
        echo "$OPENJFX_DIR not found"
        exit
    fi
fi


# download and build pplusviewer
if [ ! -d $PPLUSVIEWER_DIR ]; then
    wget -P $TMP_PPLUSVIEWER_DIR -O $PPLUSVIEWER_FILENAME $PPLUSVIEWER_DOWNLOAD_URL

    if [ ! -e $PPLUSVIEWER_FILE_PATH ]; then
        echo "$PPLUSVIEWER_FILE_PATH not found"
        exit
    fi

    unzip $PPLUSVIEWER_FILE_PATH -d $TMP_PPLUSVIEWER_DIR

    if [ ! -d $PPLUSVIEWER_DIR ]; then
        echo "$PPLUSVIEWER_DIR not found"
        exit
    fi

    cd $PPLUSVIEWER_BUILD_PATH

    javac -Xlint:deprecation --module-path $OPENJFX_LIB_DIR --add-modules javafx.controls,javafx.fxml myproject/application/winpe32/Main.java myproject/application/winpe32/ApplicationController.java  myproject/application/winpe32/BinTableRecord.java myproject/application/winpe32/DumpController.java myproject/application/winpe32/DumpTableRecord.java myproject/application/winpe32/Section.java myproject/application/winpe32/WinPE32TreeTableRecord.java

    java --module-path $OPENJFX_LIB_DIR --add-modules javafx.controls,javafx.fxml myproject.application.winpe32.Main
else
    cd $PPLUSVIEWER_BUILD_PATH

    java --module-path $OPENJFX_LIB_DIR --add-modules javafx.controls,javafx.fxml myproject.application.winpe32.Main
fi

