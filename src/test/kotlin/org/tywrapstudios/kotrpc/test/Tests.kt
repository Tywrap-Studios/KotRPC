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
    data class Scratch(
        val testSchema: RefOf<Schema>
    )

    @Test
    fun `test ref resolve`() {

        val json = Json {
            ignoreUnknownKeys = true
        }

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

        val testScratch = json.decodeFromString<Scratch>(testJson)
        val root = json.decodeFromString<OpenRpc>(rootJson)

        println(testScratch)
        println(root)

        val resolvedSchema = testScratch.testSchema.resolve(root)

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
}