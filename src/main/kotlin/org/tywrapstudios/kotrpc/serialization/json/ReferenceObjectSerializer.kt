package org.tywrapstudios.kotrpc.serialization.json

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject

class ReferenceObjectSerializer<T>(
    private val valueSerializer: KSerializer<T>
) : JsonContentPolymorphicSerializer<RefOf<*>>(RefOf::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<RefOf<T>> = when {
        element.jsonObject.containsKey($$"$ref") -> RefOf.Ref.serializer()
        else -> ValueSerializer(valueSerializer)
    }

    private class ValueSerializer<T>(private val serializer: KSerializer<T>) : KSerializer<RefOf.Value<T>> {
        override val descriptor = serializer.descriptor
        override fun deserialize(decoder: Decoder): RefOf.Value<T> {
            return RefOf.Value(serializer.deserialize(decoder))
        }

        override fun serialize(
            encoder: Encoder,
            value: RefOf.Value<T>
        ) {
            serializer.serialize(encoder, value.value)
        }
    }
}