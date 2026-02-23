plugins {
    application
}

application {
    mainClass.set("dev.tamboui.reveal.cli.Main")
}

dependencies {
    implementation(project(":tamboui-reveal-tui"))
}
