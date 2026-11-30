package org.tywrapstudios.kotrpc.openrpc

import kotlinx.serialization.Serializable

@Serializable
data class Components(
    val schemas: Map<String, Schema>
)

@Serializable
data class Schema(
    val type: String,
    val properties: Map<String, SchemaProperty>
)

@Serializable
data class SchemaProperty(
    val type: String,
)