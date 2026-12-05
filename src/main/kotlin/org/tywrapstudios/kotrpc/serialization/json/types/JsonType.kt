package org.tywrapstudios.kotrpc.serialization.json.types

import kotlinx.serialization.SerialName
import kotlin.reflect.KClass

enum class JsonType(val type: KClass<*>) {
    @SerialName("string")
    STRING(String::class),
    @SerialName("number")
    NUMBER(Number::class),
    @SerialName("integer")
    INTEGER(Int::class),
    @SerialName("object")
    OBJECT(Any::class),
    @SerialName("array")
    ARRAY(List::class),
    @SerialName("boolean")
    BOOLEAN(Boolean::class),
    @SerialName("null")
    NULL(Nothing::class)
}

//fun TypeInformation.getTypes() = when (this) {
//    is TypeInformation.SingleType -> listOf(type)
//    is TypeInformation.MultipleTypes -> types
//}