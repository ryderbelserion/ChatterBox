plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.api"

dependencies {
    compileOnly(project(":chatterbox-discord"))
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.fusion.kyori)
    compileOnly(libs.log4j2)
}