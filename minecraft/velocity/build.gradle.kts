plugins {
    id("shadow-plugin")

    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    compileOnly(project(":chatterbox-common"))
    compileOnly(libs.fusion.velocity)
    compileOnly(libs.masher.loader)

    implementation(libs.bstats.velocity)
}