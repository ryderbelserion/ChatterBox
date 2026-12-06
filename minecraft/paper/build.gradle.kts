plugins {
    id("shadow-plugin")

    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(libs.laser.paper)
    implementation(libs.bstats.paper)

    compileOnly(project(":chatterbox-common"))
    compileOnly(libs.placeholderapi)
    compileOnly(libs.masher.loader)
    compileOnly(libs.fusion.paper)
}

tasks {
    shadowJar {
        archiveFileName.set("${project.name}.jarinjar")

        listOf(
            "com.ryderbelserion.laser",
            "org.bstats"
        ).forEach { id -> relocate(id, "libs.$id") }
    }
}