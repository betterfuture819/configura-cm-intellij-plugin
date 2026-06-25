plugins {
    id("java")
    id("org.jetbrains.intellij.platform") version "2.5.0"
    id("org.jetbrains.grammarkit") version "2022.3.2.2"
}

group = "com.randlezyu"
version = "1.0.0"

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    intellijPlatform {
        intellijIdeaCommunity("2022.1")
        bundledPlugin("com.intellij.java")
    }
    compileOnly("org.jetbrains:annotations:24.0.0")
}

sourceSets {
    main {
        java {
            srcDirs("src/main/gen")
        }
    }
}

tasks {
    // JFlex lexer generation
    generateLexer {
        sourceFile.set(file("src/main/grammars/CmLexer.flex"))
        targetOutputDir.set(file("src/main/gen/com/configura/cm/lang"))
        purgeOldFiles.set(true)
    }

    compileJava {
        dependsOn(generateLexer)
        options.encoding = "UTF-8"
    }

    patchPluginXml {
        sinceBuild.set("221")
        untilBuild.set("261.*")
    }

    buildSearchableOptions {
        enabled = false
    }
}
