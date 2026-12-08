package app.android.buildlogic.config

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun Project.androidCompileSdkVersion(): Int =
    libs.findVersion("android-compile-sdk").get().requiredVersion.toInt()

internal fun Project.androidCompileSdkMinorVersion(): Int =
    libs.findVersion("android-compile-sdk-minor").get().requiredVersion.toInt()

internal fun Project.androidTargetSdkVersion(): Int =
    libs.findVersion("android-target-sdk").get().requiredVersion.toInt()

internal fun Project.androidMinSdkVersion(): Int =
    libs.findVersion("android-min-sdk").get().requiredVersion.toInt()

internal fun Project.androidBuildToolsVersion(): String =
    libs.findVersion("android-build-tools").get().requiredVersion

internal fun Project.alphaVideoPlayerVersion(): String =
    libs.findVersion("leavesczy-alphavideoplayer").get().requiredVersion
