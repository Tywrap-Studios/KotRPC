package org.tywrapstudios.kotrpc.serialization.openrpc

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.JsonSchema
import org.tywrapstudios.kotrpc.serialization.json.RefOf

@Serializable
data class ContentDescriptor(
    val name: String,
    val description: String = "",
    val summary: String = "",
    val schema: RefOf<JsonSchema>,
    val required: Boolean = false,
    val deprecated: Boolean = false
)
