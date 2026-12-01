plugins {
    `java-plugin`
}

dependencies {
    api(project(":chatterbox-discord"))
    api(project(":chatterbox-api"))

    implementation(libs.bundles.databases)
    implementation(libs.libby.core)

    compileOnly(libs.bundles.kyori)
    compileOnly(libs.fusion.kyori)
    compileOnly(libs.luckperms)
    compileOnly(libs.log4j2)
}