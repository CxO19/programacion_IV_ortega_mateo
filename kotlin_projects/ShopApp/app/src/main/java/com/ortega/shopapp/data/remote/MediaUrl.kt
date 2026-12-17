package com.ortega.shopapp.data.remote

import com.ortega.shopapp.BuildConfig

fun resolveMediaUrl(path: String?): String? {
    if (path.isNullOrBlank()) return null
    if (path.startsWith("http://") || path.startsWith("https://")) return path
    val origin = BuildConfig.API_BASE_URL.trimEnd('/').removeSuffix("/api")
    return origin + if (path.startsWith("/")) path else "/$path"
}
