package org.tywrapstudios.kotrpc.serialization.json

import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.json.types.TypeInformation

@Serializable
data class JsonSchema(
    val type: TypeInformation,
    val properties: Map<String, RefOf<JsonSchema>> = emptyMap(),
    val items: RefOf<JsonSchema>? = null
)

