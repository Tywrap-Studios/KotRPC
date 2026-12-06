package org.tywrapstudios.kotrpc.serialization.json.types

import kotlinx.serialization.Serializable

@Serializable(with = TypeInformationSerializer::class)
sealed class TypeInformation {
    data class SingleType(val type: JsonType) : TypeInformation()
    data class MultipleTypes(val types: List<JsonType>) : TypeInformation()

    @JvmName("getJsonTypes")
    fun getTypes(): List<JsonType> = when (this) {
        is SingleType -> listOf(type)
        is MultipleTypes -> types
    }
}
