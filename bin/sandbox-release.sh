#!/usr/bin/env bash

## maven clean & deploy to maven repo
sh -x ./sandbox-packages.sh
curl -uyonghzhang  -T ../target/sandbox-1.17.0-bin.zip  https://jfrog.gopayinc.com.cn/artifactory/registry-local/sre/sre-jvm-sandbox/sandbox-1.17.0-bin.zip
