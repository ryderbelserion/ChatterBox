plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.discord"

dependencies {
    compileOnlyApi(libs.jda) {
        exclude(module = "opus-java") // we don't use voice features
    }

    compileOnly(libs.fusion.core)
    compileOnly(libs.classic)
}