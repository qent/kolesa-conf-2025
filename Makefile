SHELL := /bin/bash

JAVA_HOME ?= /opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home
ANDROID_SDK_ROOT ?= $(HOME)/Library/Android/sdk
GRADLE_USER_HOME ?= $(CURDIR)/.gradle-home

export JAVA_HOME
export ANDROID_SDK_ROOT
export GRADLE_USER_HOME
export PATH := $(JAVA_HOME)/bin:$(PATH)

GRADLE := ./gradlew
MODULE := :ui-test

.PHONY: help env install-target assemble connected clean

help:
	@echo "Available targets:"
	@echo "  make env             # print environment variables used for Gradle"
	@echo "  make install-target  # push APK splits from app_extracted via adb install-multiple"
	@echo "  make assemble        # build instrumentation APK (:ui-test:assembleAndroidTest)"
	@echo "  make connected       # run connectedDebugAndroidTest suite"
	@echo "  make clean           # clean Gradle outputs"

env:
	@echo "JAVA_HOME=$(JAVA_HOME)"
	@echo "ANDROID_SDK_ROOT=$(ANDROID_SDK_ROOT)"
	@echo "GRADLE_USER_HOME=$(GRADLE_USER_HOME)"
	@echo "PATH=$(PATH)"

install-target:
	$(GRADLE) $(MODULE):installTargetApp

assemble:
	$(GRADLE) $(MODULE):assembleAndroidTest

connected:
	$(GRADLE) $(MODULE):connectedDebugAndroidTest

clean:
	$(GRADLE) clean
