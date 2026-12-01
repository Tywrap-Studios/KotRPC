package org.tywrapstudios.kotrpc.serialization.json

import kotlinx.serialization.Serializable

@Serializable
data class JsonSchema(
    val type: String,
    val properties: Map<String, SchemaProperty>? = null
)

@Serializable
data class SchemaProperty(
    val type: String,
    val items: RefOf<JsonSchema>? = null
)
