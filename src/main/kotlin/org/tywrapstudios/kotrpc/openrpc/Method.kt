package org.tywrapstudios.kotrpc.openrpc

import kotlinx.serialization.Serializable

@Serializable
data class Method(
    val name: String,
    val description: String? = null,
    val summary: String? = null,
    val params: List<ContentDescriptor>,
    val result: ContentDescriptor? = null
)
