package io.featurama.sdk.model

import kotlinx.serialization.Serializable

@Serializable
data class ProjectConfig(
    val branding: Branding,
    val emailCollection: String = "none",
    // Older servers omit reviewLinks entirely.
    val reviewLinks: ReviewLinks? = null
) {
    @Serializable
    data class Branding(
        val showBranding: Boolean
    )

    @Serializable
    data class ReviewLinks(
        val appStoreUrl: String? = null,
        val playStoreUrl: String? = null
    )
}
