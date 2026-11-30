
ECOSYSTEM=/Users/sandy/git/cascara/ecosystem

/usr/bin/env /Library/Java/JavaVirtualMachines/zulu-25.jdk/Contents/Home/bin/java \
-da --add-exports=jdk.javadoc/jdk.javadoc.internal.tool=markista -XX:+ShowCodeDetailsInExceptionMessages \
--module-path /Users/sandy/git/markista/markista/markista-doclet/build/classes/java/main:/Users/sandy/git/markista/markista/markista-doclet/build/resources/main:/Users/sandy/git/cascara/modulepath \
-m markista/io.github.sandydunlop.markista.doclet.MarkdownDoclet \
-doclet io.github.sandydunlop.markista.doclet.MarkdownDoclet \
-docletpath /Users/sandy/git/markista/markista/markista-doclet/build/classes/java/main \
-tabs \
-d /Users/sandy/git/cascara/ecosystem/other/qishr.github.io/src/docs/javadoc/latest \
--show-module-contents all \
-link https://openjfx.io/javadoc/25/ \
-link https://docs.oracle.com/en/java/java-components/javafx/25/docs/ \
--module-path /Users/sandy/git/cascara/modulepath \
--module cascara.common,cascara.common.annotation,cascara.common.io,cascara.schema,cascara.lang.json,cascara.lang.xml,cascara.lang.yaml,cascara.macos.files,cascara.macos.menus,cascara.ui \
--module-source-path cascara.common.annotation=$ECOSYSTEM/core/cascara-common-annotation/src/main/java \
--module-source-path cascara.common=$ECOSYSTEM/core/cascara-common/cascara-common-lib/src/main/java \
--module-source-path cascara.common.io=$ECOSYSTEM/core/cascara-common-io/cascara-common-io-lib/src/main/java \
--module-source-path cascara.lang.json=$ECOSYSTEM/core/cascara-lang-json/src/main/java \
--module-source-path cascara.lang.xml=$ECOSYSTEM/core/cascara-lang-xml/src/main/java \
--module-source-path cascara.lang.yaml=$ECOSYSTEM/core/cascara-lang-yaml/src/main/java \
--module-source-path cascara.schema=$ECOSYSTEM/core/cascara-schema/cascara-schema-lib/src/main/java \
--module-source-path cascara.lang.ct=$ECOSYSTEM/extra/cascara-lang-ct/ct-dsl/src/main/java \
--module-source-path cascara.ui=$ECOSYSTEM/extra/cascara-ui/cascara-ui-lib/src/main/java \
--module-source-path cascara.macos.files=$ECOSYSTEM/studio/cascara-macos-files/src/main/java \
--module-source-path cascara.macos.menus=$ECOSYSTEM/studio/cascara-macos-menus/src/main/java


#--module-path /Users/sandy/git/cascara/ecosystem/core/cascara-ui/cascara-ui/build/modulepath:/Users/sandy/git/cascara/ecosystem/studio/cascara-macos-files/build/modulepath/cascara-macos-files-1.1.1.jar:/Users/sandy/git/cascara/ecosystem/studio/cascara-macos-menus/build/modulepath/cascara-macos-menus-0.2.1.jar \

# --flatten-packages \