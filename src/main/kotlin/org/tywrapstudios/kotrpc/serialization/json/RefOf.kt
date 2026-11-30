package org.tywrapstudios.kotrpc.serialization.json

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable(with = ReferenceObjectSerializer::class)
sealed class RefOf<out T> {
    data class Value<T>(val value: T) : RefOf<T>()
    @Serializable
    data class Ref(@SerialName($$"$ref") val ref: String) : RefOf<Nothing>()
}