package org.tywrapstudios.kotrpc.test

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.tywrapstudios.kotrpc.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.openrpc.Schema
import org.tywrapstudios.kotrpc.openrpc.SchemaProperty
import org.tywrapstudios.kotrpc.serialization.json.RefOf
import org.tywrapstudios.kotrpc.serialization.json.resolve
import kotlin.test.Test
import kotlin.test.assertEquals

class Tests {

    @Serializable
    data class TestObject(
        val testSchema: RefOf<Schema>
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
        "testSchema": {
            "$ref": "#/components/schemas/test_object"
        }
    }
""".trimIndent()

        val testObject = json.decodeFromString<TestObject>(testJson)
        val root = json.decodeFromString<OpenRpc>(rootJson)

        println(testObject)
        println(root)

        val resolvedSchema = testObject.testSchema.resolve(root)

        println(resolvedSchema)

        assertEquals(
            RefOf.Value(
                Schema(
                    "object",
                    mapOf(
                        "test_property" to SchemaProperty(type = "string")
                    )
                )
            ),
            resolvedSchema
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
        "testSchema": {
            "$ref": "#/components/schemas/test_object"
        }
    }
""".trimIndent()

        val testObject = json.decodeFromString<TestObject>(testJson)
        val root = json.decodeFromString<OpenRpc>(rootJson)

        println(testObject)
        println(root)

        val resolvedSchema = testObject.testSchema.resolve(root)

        println(resolvedSchema)

        assertEquals(
            RefOf.Value(
                Schema(
                    "object",
                    mapOf(
                        "test_array" to SchemaProperty(
                            "array",
                            RefOf.Value(Schema("string"))
                        ),
                        "test_array_ref" to SchemaProperty(
                            "array",
                            RefOf.Ref("#/components/schemas/test_array_object")
                        )
                    )
                )
            ),
            resolvedSchema
        )

        val resolvedTestArrayObject = resolvedSchema.value.properties!!["test_array_ref"]!!.items?.resolve(root)

        println(resolvedTestArrayObject)

        assertEquals(
            RefOf.Value(
                Schema(
                    "object",
                    mapOf(
                        "test" to SchemaProperty(
                            "string"
                        )
                    )
                )
            ),
            resolvedTestArrayObject
        )
    }
}