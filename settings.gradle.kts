pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")

        gradlePluginPortal()
    }
}

rootProject.name = "ChatterBox"

listOf(
    //"hytale" to "hytale",

    //"minecraft/velocity" to "velocity",
    //"minecraft/fabric" to "fabric",
    "minecraft/paper" to "paper",

    "discord" to "discord",
    "common" to "common",
    "api" to "api"
).forEach {
    includeProject(it)
}

fun includeProject(pair: Pair<String, String>): Unit = includeProject(pair.first, pair.second)

fun includeProject(name: String, block: ProjectDescriptor.() -> Unit) {
    include(name)
    project(":$name").apply(block)
}

fun includeProject(path: String, name: String) {
    includeProject(name) {
        this.name = "${rootProject.name.lowercase()}-$name"
        this.projectDir = File(path)
    }
}

fun includeProject(name: String) {
    includeProject(name) {
        this.name = "${rootProject.name.lowercase()}-$name"
    }
}