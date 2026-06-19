plugins {
    java
}

group = "com.example"
version = "1.0.0"

java {
    toolchain {
        // Minecraft 26.1.2 runs on Java 25.
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")   // Paper
    maven("https://mvn.lumine.io/repository/maven-public/")      // MythicMobs / MythicCrucible
    maven("https://repo.oraxen.com/releases")                   // Oraxen
    maven("https://repo.mineinabyss.com/releases")              // ModelEngine API mirror (optional)
    maven("https://jitpack.io")
}

val paperApiVersion: String by project
val mythicVersion: String by project
val oraxenVersion: String by project

dependencies {
    compileOnly("io.papermc.paper:paper-api:$paperApiVersion")

    // MythicMobs API. MythicCrucible items are reachable via the MythicMobs
    // ItemManager, so the Crucible jar isn't needed just to give/spawn them.
    compileOnly("io.lumine:Mythic-Dist:$mythicVersion")
    // compileOnly("io.lumine:MythicCrucible:${project.property("crucibleVersion")}")

    // Oraxen API.
    compileOnly("io.th0rgal:oraxen:$oraxenVersion")

    // ModelEngine is premium and only *detected* by this plugin (the model is
    // applied via the MythicMobs `model` mechanic). Uncomment + drop the jar
    // into plugin/libs/ only if you start calling ModelEngineAPI directly.
    // compileOnly(files("libs/${project.property("modelEngineJar")}"))
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("plugin.yml") {
        expand(props)
    }
}
