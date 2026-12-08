plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    compileOnly(project(":chatterbox-common"))

    implementation(libs.bstats.velocity)

    compileOnly(libs.fusion.velocity)
}