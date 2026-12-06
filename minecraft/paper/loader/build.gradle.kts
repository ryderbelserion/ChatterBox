plugins {
    id("shadow-plugin")

    `paper-plugin`
}

project.group = "${rootProject.group}.loader.paper"

dependencies {
    compileOnly(libs.masher.loader)
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }
}