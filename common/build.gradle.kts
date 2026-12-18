plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.common"

dependencies {
    compileOnlyApi(project(":chatterbox-api"))

    // shaded upstream in paper-loader
    compileOnlyApi(libs.masher.loader)

    // this needs to be runtime loaded, and in the future. I want to move the configuration loading before this loads just to check whether to load certain dependencies.
    implementation(libs.bundles.databases)

    // provided at runtime by me.
    compileOnly(libs.fusion.kyori)

    // all provided at runtime elsewhere.
    compileOnly(libs.bundles.kyori)
    compileOnly(libs.luckperms)
    compileOnly(libs.log4j2)
}