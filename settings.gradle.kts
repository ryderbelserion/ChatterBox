pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/")

        gradlePluginPortal()
    }
}

rootProject.name = "ChatterBox"

listOf(
    "minecraft/velocity" to "velocity",

    "minecraft/paper/loader" to "paper-loader",
    "minecraft/paper" to "paper",

    "modules/discord" to "discord",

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