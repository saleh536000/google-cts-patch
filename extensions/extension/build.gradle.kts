group = "app.revanced"

patches {
    about {
        name = "Google Circle to Search Patches"
        description = "Patches to force Circle to Search and disable Gemini in Google App"
        source = "git@github.com:saleh536000/google-cts-patch.git"
        author = "saleh536000"
        contact = "contact@revanced.app"
        website = "https://github.com"
        license = "GNU General Public License v3.0"
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-receivers")
    }
}
