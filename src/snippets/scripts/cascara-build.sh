#!/bin/zsh

CASCARA_MODULES=(
"cascara-common-annotation"
"cascara-common"
"cascara-lang-json"
"cascara-lang-xml"
"cascara-lang-yaml"
"cascara-common-io"
"cascara-schema"
"cascara-format-vsix"
"cascara-lang-ct"
"cascara-ui"
"cascara-logging-log4j"
"cascara-test-common-junit"
)

for mod in "${CASCARA_MODULES[@]}"; do
  cd $mod
  ./gradlew build publishToMavenLocal -x check -x javadoc || exit 1
  cd ..
done