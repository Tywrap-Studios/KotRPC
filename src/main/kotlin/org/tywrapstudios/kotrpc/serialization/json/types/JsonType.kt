package org.tywrapstudios.kotrpc.serialization.json.types

import javax.lang.model.type.NullType
import kotlin.reflect.KType
import kotlin.reflect.typeOf

sealed class JsonType(open val type: KType, val name: String) {

    companion object {
        fun valueOf(name: String): JsonType {
            return when (name) {
                "string" -> JsonString
                "number" -> JsonNumber
                "integer" -> JsonInteger
                "boolean" -> JsonBoolean
                "object" -> JsonObject
                "array" -> JsonArray
                "null" -> JsonNull
                else -> throw IllegalArgumentException("Unknown JSON type: $name")
            }
        }
    }

    object JsonString : JsonType(typeOf<String>(), "string")

    object JsonNumber : JsonType(typeOf<Number>(), "number")

    object JsonInteger : JsonType(typeOf<Int>(), "integer")

    object JsonBoolean : JsonType(typeOf<Boolean>(), "boolean")

    object JsonObject : JsonType(typeOf<Any>(), "object")

    object JsonArray : JsonType(typeOf<List<*>>(), "array")

    object JsonNull : JsonType(typeOf<NullType>(), "null")
}