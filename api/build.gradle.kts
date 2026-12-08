plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.api"

dependencies {
    compileOnlyApi(project(":chatterbox-discord"))

    // provided at runtime by me.
    compileOnly(libs.fusion.kyori)

    // all provided at runtime elsewhere.
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.log4j2)
}