package org.tywrapstudios.kotrpc.serialization.openrpc

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.RefOf

@Serializable
data class Method(
    val name: String,
    val description: String = "",
    val summary: String = "",
    val params: List<ContentDescriptor>,
    val result: ContentDescriptor? = null,
    val errors: List<RefOf<Error>> = emptyList()
)
