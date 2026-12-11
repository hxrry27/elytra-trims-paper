plugins {
    java
}

group = "dev.hxrry"
version = "${sc.properties["mod.version"]}+${sc.properties["deps.minecraft"]}"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(sc.properties.getAs<Int>("deps.java")))
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.codemc.io/repository/maven-public/") // NBTAPI
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:${sc.properties["deps.paper"]}")
    compileOnly("de.tr7zw:item-nbt-api-plugin:${sc.properties["deps.nbtapi"]}")
}

tasks {
    processResources {
        val props = mapOf(
            "version" to project.version.toString(),
            "minecraft" to sc.current.version,
            "data_format" to sc.properties["pack.data_format"],
        )
        inputs.properties(props)

        filesMatching(listOf("paper-plugin.yml", "datapack/pack.mcmeta")) {
            expand(props)
        }
        if (sc.current.parsed < "26.1") exclude("datapack/data/minecraft/recipe/elytra_dyed.json")
    }

    jar {
        archiveBaseName.set("elytratrims-paper")
    }
}
