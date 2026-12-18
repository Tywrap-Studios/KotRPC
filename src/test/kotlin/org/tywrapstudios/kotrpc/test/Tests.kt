package org.tywrapstudios.kotrpc.test

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.tywrapstudios.kotrpc.serialization.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.serialization.json.JsonSchema
import org.tywrapstudios.kotrpc.serialization.json.RefOf
import org.tywrapstudios.kotrpc.serialization.json.resolve
import org.tywrapstudios.kotrpc.serialization.json.types.JsonType
import org.tywrapstudios.kotrpc.serialization.json.types.TypeInformation
import kotlin.test.Test
import kotlin.test.assertEquals

class Tests {

    @Serializable
    data class TestObject(
        val testJsonSchema: RefOf<JsonSchema>
    )

    val json = Json {
        ignoreUnknownKeys = true
    }

    @Test
    fun `test ref resolve`() {

        val rootJson = """
    {
        "openrpc": "1.0.0",
        "info": {
            "title": "My API",
            "version": "1.0.0"
        },
        "methods": [

        ],
        "components": {
            "schemas": {
                "test_object": {
                    "type": "object",
                    "properties": {
                        "test_property": {
                            "type": "string"
                        }
                    }
                }
            }
        }
    }
""".trimIndent()


        val testJson = $$"""
    {
        "testJsonSchema": {
            "$ref": "#/components/schemas/test_object"
        }
    }
""".trimIndent()

        val testObject = json.decodeFromString<TestObject>(testJson)
        val root = json.decodeFromString<OpenRpc>(rootJson)

        println(testObject)
        println(root)

        val resolvedJsonSchema = testObject.testJsonSchema.resolve(root)

        println(resolvedJsonSchema)

        assertEquals(
            RefOf.Value(
                JsonSchema(
                    TypeInformation.SingleType(JsonType.JsonObject),
                    mapOf(
                        "test_property" to RefOf.Value(JsonSchema(TypeInformation.SingleType(JsonType.JsonString)))
                    )
                )
            ),
            resolvedJsonSchema
        )
    }

    @Test
    fun `test ref resolve with array type`() {
        val rootJson = $$"""
    {
        "openrpc": "1.0.0",
        "info": {
            "title": "My API",
            "version": "1.0.0"
        },
        "methods": [

        ],
        "components": {
            "schemas": {
                "test_object": {
                    "type": "object",
                    "properties": {
                        "test_array": {
                            "type": "array",
                            "items": {
                                "type": "string"
                            }
                        },
                        "test_array_ref": {
                            "type": "array",
                            "items": {
                                "$ref": "#/components/schemas/test_array_object"
                            }
                        }
                    }
                },
                "test_array_object": {
                    "type": "object",
                    "properties": {
                        "test": {
                            "type": "string"
                        }
                    }
                }
            }
        }
    }
""".trimIndent()


        val testJson = $$"""
    {
        "testJsonSchema": {
            "$ref": "#/components/schemas/test_object"
        }
    }
""".trimIndent()

        val testObject = json.decodeFromString<TestObject>(testJson)
        val root = json.decodeFromString<OpenRpc>(rootJson)

        println(testObject)
        println(root)

        val resolvedJsonSchema = testObject.testJsonSchema.resolve(root)

        println(resolvedJsonSchema)

        assertEquals(
            RefOf.Value(
                JsonSchema(
                    TypeInformation.SingleType(JsonType.JsonObject),
                    mapOf(
                        "test_array" to RefOf.Value(JsonSchema(
                            TypeInformation.SingleType(JsonType.JsonArray),
                            items = RefOf.Value(JsonSchema(TypeInformation.SingleType(JsonType.JsonString)))
                        )),
                        "test_array_ref" to RefOf.Value(JsonSchema(
                            TypeInformation.SingleType(JsonType.JsonArray),
                            items = RefOf.Ref("#/components/schemas/test_array_object")
                        ))
                    )
                )
            ),
            resolvedJsonSchema
        )

        val resolvedTestArrayObject = resolvedJsonSchema.value.properties["test_array_ref"]!!.resolve(root).value.items?.resolve(root)

        println(resolvedTestArrayObject)

        assertEquals(
            RefOf.Value(
                JsonSchema(
                    TypeInformation.SingleType(JsonType.JsonObject),
                    mapOf(
                        "test" to RefOf.Value(JsonSchema(
                            TypeInformation.SingleType(JsonType.JsonString)
                        ))
                    )
                )
            ),
            resolvedTestArrayObject
        )
    }

    @Test
    fun `test minecraft openrpc`() {
        val testJson = javaClass.getResourceAsStream("/openrpc.json")
            ?.bufferedReader()
            ?.use { it.readText() }

        val decode = json.decodeFromString<OpenRpc>(testJson!!)

        println(decode)
    }
}