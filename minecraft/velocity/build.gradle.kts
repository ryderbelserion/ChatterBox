plugins {
    id("shadow-plugin")

    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    compileOnly(project(":chatterbox-common"))

    implementation(libs.fusion.velocity)
    implementation(libs.bstats.velocity)
}

tasks {
    runVelocity {
        velocityVersion(libs.versions.velocity.get())
    }
}