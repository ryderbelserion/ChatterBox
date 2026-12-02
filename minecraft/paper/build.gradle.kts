plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(project(":chatterbox-common"))

    implementation(libs.fusion.paper)

    implementation(libs.laser.paper)

    implementation(libs.bstats.paper)

    implementation(libs.libby.paper)

    compileOnly(libs.placeholderapi)
}

tasks {
    shadowJar {
        listOf(
            "com.ryderbelserion.fusion",

            "io.leangen.geantyref",

            "dev.triumphteam.cmd",
            "org.spongepowered",
            "com.zaxxer.hikari",

            "org.jspecify",
            "org.tinylog",
            "com.google",
            "org.bstats",
            "org.yaml"
        ).forEach { relocate(it, "libs.$it") }
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }
}