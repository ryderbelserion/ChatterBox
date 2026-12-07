plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    implementation(project(":chatterbox-common", configuration = "shadow"))

    implementation(libs.bstats.velocity)

    compileOnly(libs.fusion.velocity)
}