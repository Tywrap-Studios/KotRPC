package org.tywrapstudios.kotrpc.serialization.openrpc

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.JsonSchema

@Serializable
data class Components(
    val schemas: Map<String, JsonSchema> = emptyMap(),
    val errors: Map<String, Error> = emptyMap()
)