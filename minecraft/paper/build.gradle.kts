plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(project(":chatterbox-common"))

    implementation(libs.bstats.paper)

    compileOnly(libs.placeholderapi)
    compileOnly(libs.fusion.paper)
    compileOnly(libs.laser.paper)
}

tasks {
    shadowJar {
        archiveFileName.set("${project.name}.jarinjar")

        listOf(
            "org.bstats"
        ).forEach { id -> relocate(id, "libs.$id") }
    }
}