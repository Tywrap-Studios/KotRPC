package org.tywrapstudios.kotrpc.openrpc

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.RefOf

@Serializable
data class Components(
    val schemas: Map<String, Schema>
)

@Serializable
data class Schema(
    val type: String,
    val properties: Map<String, SchemaProperty>? = null
)

@Serializable
data class SchemaProperty(
    val type: String,
    val items: RefOf<Schema>? = null
)