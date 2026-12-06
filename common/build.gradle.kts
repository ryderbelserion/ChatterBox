plugins {
    `shadow-plugin`
}

dependencies {
    api(project(":chatterbox-discord"))
    api(project(":chatterbox-api"))

    // this needs to be runtime loaded, and in the future. I want to move the configuration loading before this loads just to check whether to load certain dependencies.
    implementation(libs.bundles.databases)

    compileOnly(libs.masher.loader) // this isn't.

    compileOnly(libs.fusion.kyori) // this is throwing class not found.

    // all provided at runtime elsewhere.
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.luckperms)
    compileOnly(libs.log4j2)
}