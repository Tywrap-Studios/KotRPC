package org.tywrapstudios.kotrpc.serialization.json.types

import kotlinx.serialization.SerialName

enum class JsonType {
    @SerialName("string")
    STRING,
    @SerialName("number")
    NUMBER,
    @SerialName("integer")
    INTEGER,
    @SerialName("object")
    OBJECT,
    @SerialName("array")
    ARRAY,
    @SerialName("boolean")
    BOOLEAN,
    @SerialName("null")
    NULL
}

//fun TypeInformation.getTypes() = when (this) {
//    is TypeInformation.SingleType -> listOf(type)
//    is TypeInformation.MultipleTypes -> types
//}