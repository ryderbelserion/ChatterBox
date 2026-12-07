plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(project(":chatterbox-common", configuration = "shadow"))

    implementation(libs.bstats.paper)

    compileOnly(libs.placeholderapi)
    compileOnly(libs.fusion.paper)
    compileOnly(libs.laser.paper)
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