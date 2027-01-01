package com.devstrike.henosis.core.config

/**
 * The Android names the generated wrappers will use, derived from `targets:` in one place so the
 * generators and `heno doctor` can never disagree about them.
 */
object WrapperNames {
    /** Android package, namespace and Gradle group of the Flutter plugin: `com.devstrike` + `sample_sdk` → `com.devstrike.sample_sdk`. */
    fun flutterAndroidPackage(
        org: String,
        packageName: String,
    ): String = "$org.$packageName"

    /** Maven coordinates the Flutter plugin's Android library builds as: `group:artifact`, the group from [flutterAndroidPackage]. */
    fun flutterCoordinates(
        org: String,
        packageName: String,
    ): String = "${flutterAndroidPackage(org, packageName)}:$packageName"

    /**
     * Android package and namespace of the React Native module:
     * `@devstrike/sample-sdk` → `com.devstrike.samplesdk`; `sample-sdk` → `com.samplesdk`.
     */
    fun reactNativeAndroidPackage(npmName: String): String {
        val scope = npmName.takeIf { it.startsWith("@") }?.substringBefore('/')?.removePrefix("@")
        val name = npmName.substringAfterLast('/')
        return listOfNotNull("com", scope, name).joinToString(".") { segment(it) }
    }

    private fun segment(text: String): String {
        val cleaned = text.lowercase().replace(Regex("[^a-z0-9]"), "")
        return if (cleaned.isEmpty() || !cleaned[0].isLetter()) "p$cleaned" else cleaned
    }
}
