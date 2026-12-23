group = "duyd3v"

patches {
    about {
        name = "DuyD3v Patches"
        description = "Patches for use with Morphe by Duy-D3v"
        source = "https://github.com/Duy-D3v/DuyD3v-Patches"
        author = "Duy-D3v"
        contact = "na"
        website = "https://github.com/Duy-D3v/DuyD3v-Patches"
        license = "GPLv3"
    }
}

dependencies {
    // Used by JsonGenerator.
    implementation(libs.gson)

    implementation(libs.morphe.patches.library)
}

tasks {
    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        dependsOn("buildAndroid")

        classpath = sourceSets["main"].runtimeClasspath
        mainClass.set("app.morphe.util.PatchListGeneratorKt")
    }

    // Used by gradle-semantic-release-plugin.
    publish {
        dependsOn("generatePatchesList")
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs = listOf("-Xcontext-parameters")
    }
}
