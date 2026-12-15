package org.tywrapstudios.kotrpc.serialization.json

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.tywrapstudios.kotrpc.serialization.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.serialization.openrpc.Error

@Serializable(with = ReferenceObjectSerializer::class)
sealed class RefOf<out T> {
    data class Value<T>(val value: T) : RefOf<T>()
    @Serializable
    data class Ref(@SerialName($$"$ref") val ref: String) : RefOf<Nothing>()
}

@JvmName("resolveJsonSchema")
fun RefOf<JsonSchema>.resolve(root: OpenRpc): RefOf.Value<JsonSchema> {
    return when (this) {
        is RefOf.Value -> this
        is RefOf.Ref -> {
            val ref = this.ref.removePrefix("#/components/schemas/")
            val value = root.components.schemas[ref] ?: error("Reference $ref not found in components")
            RefOf.Value(value)
        }
    }
}

@JvmName("resolveError")
fun RefOf<Error>.resolve(root: OpenRpc): RefOf.Value<Error> {
    return when (this) {
        is RefOf.Value -> this
        is RefOf.Ref -> {
            val ref = this.ref.removePrefix("#/components/errors/")
            val value = root.components.errors[ref] ?: error("Reference $ref not found in components")
            RefOf.Value(value)
        }
    }
}