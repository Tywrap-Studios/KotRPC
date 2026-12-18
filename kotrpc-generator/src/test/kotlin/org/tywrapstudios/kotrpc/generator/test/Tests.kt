package org.tywrapstudios.kotrpc.generator.test

import com.squareup.kotlinpoet.FileSpec
import kotlinx.serialization.json.Json
import org.tywrapstudios.kotrpc.generator.impl.MethodGenerator
import org.tywrapstudios.kotrpc.generator.input.MethodInputData
import org.tywrapstudios.kotrpc.generator.input.ParamInputData
import org.tywrapstudios.kotrpc.generator.input.ResultInputData
import org.tywrapstudios.kotrpc.serialization.openrpc.ContentDescriptor
import org.tywrapstudios.kotrpc.serialization.openrpc.Info
import org.tywrapstudios.kotrpc.serialization.openrpc.Method
import org.tywrapstudios.kotrpc.serialization.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.serialization.json.JsonSchema
import org.tywrapstudios.kotrpc.serialization.json.RefOf
import org.tywrapstudios.kotrpc.serialization.json.types.JsonType
import org.tywrapstudios.kotrpc.serialization.json.types.TypeInformation
import kotlin.io.path.Path
import kotlin.reflect.typeOf
import kotlin.test.Test
import kotlin.test.assertEquals

class Tests {

    val json = Json {
        ignoreUnknownKeys = true
    }

    @Test
    fun `openrpc object transformation`() {
        val root = OpenRpc(
            "",
            Info("", ""),
            emptyList()
        )

        val method = Method(
            name = "testMethod",
            params = listOf(
                ContentDescriptor(
                    name = "test1",
                    schema = RefOf.Value(JsonSchema(
                        type = TypeInformation.SingleType(JsonType.JsonString)
                    ))
                ),
                ContentDescriptor(
                    name = "test2",
                    schema = RefOf.Value(JsonSchema(
                        type = TypeInformation.MultipleTypes(listOf(JsonType.JsonString, JsonType.JsonNumber))
                    ))
                )
            )
        )

        val methodInputs = MethodInputData.fromMethod(method, root)

        println(methodInputs)

        val expected = listOf(
            MethodInputData(
                name = "testMethod",
                params = listOf(
                    ParamInputData(
                        name = "test1",
                        type = typeOf<String>()
                    ),
                    ParamInputData(
                        name = "test2",
                        type = typeOf<String>()
                    )
                ),
                result = ResultInputData(typeOf<Unit>())
            ),
            MethodInputData(
                name = "testMethod",
                params = listOf(
                    ParamInputData(
                        name = "test1",
                        type = typeOf<String>()
                    ),
                    ParamInputData(
                        name = "test2",
                        type = typeOf<Number>()
                    )
                ),
                result = ResultInputData(typeOf<Unit>())
            )
        )

        assertEquals(expected, methodInputs)
    }

    @Test
    fun `test notification generation`() {
        val method = MethodInputData(
            name = "testMethod",
            params = listOf(
                ParamInputData(
                    name = "test1",
                    type = typeOf<String>()
                ),
                ParamInputData(
                    name = "test2",
                    type = typeOf<String>()
                )
            ),
            result = ResultInputData(typeOf<Unit>())
        )

        val generated = MethodGenerator().generate(method)
        println(generated.toString())

        val fileSpec = FileSpec
            .builder("org.tywrapstudios.kotrpc.generated", "TestResult")
            .addFunction(generated)
            .build()

        println(fileSpec.toString())
    }

    @Test
    fun `test call generation`() {
        val method = MethodInputData(
            name = "testMethod",
            params = listOf(
                ParamInputData(
                    name = "test1",
                    type = typeOf<String>()
                ),
                ParamInputData(
                    name = "test2",
                    type = typeOf<String>()
                )
            ),
            result = ResultInputData(typeOf<Int>())
        )

        val generated = MethodGenerator().generate(method)
        println(generated.toString())

        val fileSpec = FileSpec
            .builder("org.tywrapstudios.kotrpc.generated", "TestResult")
            .addFunction(generated)
            .build()

        println(fileSpec.toString())
    }

    @Test
    fun `test generation with minecraft`() {
        val testJson = javaClass.getResourceAsStream("/openrpc.json")
            ?.bufferedReader()
            ?.use { it.readText() }

        val decode = json.decodeFromString<OpenRpc>(testJson!!)

        val methodInputs = decode.methods.flatMap { MethodInputData.fromMethod(it, decode) }

        val fileSpec = FileSpec
            .builder("org.tywrapstudios.kotrpc.generated", "TestResult")
            .addFileComment("### This file is GENERATED. Do not edit. ###")
            .indent("    ")
            .apply {
                methodInputs.forEach { methodInput ->
                    val generated = MethodGenerator().generate(methodInput)
                    addFunction(generated)
                }
            }
            .build()

        println(fileSpec.toString())
        fileSpec.writeTo(Path("../src/test/kotlin"))
    }
}