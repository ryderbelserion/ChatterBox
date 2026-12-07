@file:Suppress("PackageDirectoryMismatch")

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.kotlin.dsl.support.uppercaseFirstChar

plugins {
    id("net.darkhax.curseforgegradle")

    id("shared-plugin")
}

val libs: VersionCatalog = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

tasks.register("publishCurseForge", net.darkhax.curseforgegradle.TaskPublishCurseForge::class) {
    description = rootProject.file("README.md").readText()
    apiToken = System.getenv("CURSEFORGE_TOKEN")

    val projectId = rootProject.property("cf_project_id") as String?

    val mainFile = upload(projectId, tasks.named<ShadowJar>("shadowJar").flatMap { it.archiveFile })

    mainFile.addGameVersion(rootProject.property("cf_game_version") as String?)
    mainFile.releaseType = rootProject.ext.get("release_type").toString().uppercaseFirstChar()
    mainFile.displayName = "${rootProject.version as String}-${project.name}"
    mainFile.changelog = rootProject.file("changelog.md").readText()

}