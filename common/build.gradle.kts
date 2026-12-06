plugins {
    `shadow-plugin`
}

dependencies {
    api(project(":chatterbox-discord"))
    api(project(":chatterbox-api"))

    implementation(libs.masher.loader)

    compileOnly(libs.bundles.databases)
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.fusion.kyori)
    compileOnly(libs.luckperms)
    compileOnly(libs.log4j2)
}