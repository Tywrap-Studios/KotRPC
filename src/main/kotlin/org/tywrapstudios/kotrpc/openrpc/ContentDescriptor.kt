package org.tywrapstudios.kotrpc.openrpc

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.JsonSchema

@Serializable
data class ContentDescriptor(
    val name: String,
    val description: String? = null,
    val summary: String? = null,
    val schema: JsonSchema,
    val required: Boolean = false,
    val deprecated: Boolean = false
)
