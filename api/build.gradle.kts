plugins {
    `java-plugin`
}

dependencies {
    compileOnly(project(":chatterbox-discord"))
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.fusion.kyori)
    compileOnly(libs.log4j2)
}