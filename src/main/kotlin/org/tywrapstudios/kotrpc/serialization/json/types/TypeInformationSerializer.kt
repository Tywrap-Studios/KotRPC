package org.tywrapstudios.kotrpc.serialization.json.types

import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ArraySerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonContentPolymorphicSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

class TypeInformationSerializer : JsonContentPolymorphicSerializer<TypeInformation>(TypeInformation::class) {
    override fun selectDeserializer(element: JsonElement): DeserializationStrategy<TypeInformation> {
        println("TypeInformationSerializer.selectDeserializer: element = $element")
        return when {
            element is JsonArray -> MultipleTypesSerializer()
            else -> SingleTypeSerializer()
        }
    }

    private class SingleTypeSerializer : KSerializer<TypeInformation.SingleType> {
        private val serializer = String.serializer()
        override val descriptor = serializer.descriptor

        override fun serialize(
            encoder: Encoder,
            value: TypeInformation.SingleType
        ) {
            serializer.serialize(encoder, value.type.name.lowercase())
        }

        override fun deserialize(decoder: Decoder): TypeInformation.SingleType {
            val jsonType = JsonType.valueOf(serializer.deserialize(decoder).uppercase())
            return TypeInformation.SingleType(jsonType)
        }
    }

    private class MultipleTypesSerializer : KSerializer<TypeInformation.MultipleTypes> {
        private val serializer = ListSerializer(String.serializer())
        override val descriptor = serializer.descriptor

        override fun serialize(
            encoder: Encoder,
            value: TypeInformation.MultipleTypes
        ) {
            serializer.serialize(encoder, value.types.map { it.name.lowercase() })
        }

        override fun deserialize(decoder: Decoder): TypeInformation.MultipleTypes {
            val list = serializer.deserialize(decoder).map { JsonType.valueOf(it.uppercase()) }
            return TypeInformation.MultipleTypes(list)
        }
    }
}