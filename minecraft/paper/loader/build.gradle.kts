plugins {
    id("shadow-plugin")

    `paper-plugin`
}

project.group = "${rootProject.group}.loader.paper"

dependencies {
    implementation(libs.masher.loader)
}

tasks {
    shadowJar {
        from(project(":chatterbox-paper").tasks.shadowJar.get())
    }
}