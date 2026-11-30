package org.tywrapstudios.kotrpc.openrpc

import kotlinx.serialization.Serializable

@Serializable
data class Method(
    val name: String,
    val description: String?,
    val summary: String?,
)
