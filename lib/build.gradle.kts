import com.vanniktech.maven.publish.AndroidSingleVariantLibrary
import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.SourcesJar

plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.publish)
}

android {
    namespace = "com.seo4d696b75.compose.material3.picker"
    compileSdk {
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    composeCompiler {
        val reportDir = layout.buildDirectory.dir("compose_compiler")
        reportsDestination = reportDir
        metricsDestination = reportDir
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    api(libs.androidx.compose.material3)
    api(libs.androidx.compose.foundation)
    api(libs.kotlinx.collections.immutable)
}

// publish via Central Portal
// @see https://vanniktech.github.io/gradle-maven-publish-plugin/central/
mavenPublishing {
    configure(
        AndroidSingleVariantLibrary(
            javadocJar = JavadocJar.Javadoc(),
            sourcesJar = SourcesJar.Sources(),
            variant = "release",
        )
    )

    publishToMavenCentral(automaticRelease = true)
    signAllPublications()

    coordinates(
        groupId = "com.seo4d696b75.compose",
        artifactId = "material3-picker",
        version = libs.versions.publish.get(),
    )

    pom {
        name = "Compose Material3 Picker"
        description = "Android Jetpack Compose picker compatible with Material3."
        url = "https://github.com/Seo-4d696b75/compose-m3-picker"
        licenses {
            license {
                name = "The Apache Software License, Version 2.0"
                url = "http://www.apache.org/licenses/LICENSE-2.0.txt"
                distribution = "repo"
            }
        }
        developers {
            developer {
                id = "seo4d696b75"
                name = "Seo-4d696b75"
                email = "s.kaoru509@gmail.com"
            }
        }
        scm {
            connection = "scm:git:https://github.com/Seo-4d696b75/compose-m3-picker.git"
            developerConnection =
                "scm:git:ssh://github.com/Seo-4d696b75/compose-m3-picker.git"
            url = "https://github.com/Seo-4d696b75/compose-m3-picker"
        }
    }
}
