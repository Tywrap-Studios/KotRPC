package org.tywrapstudios.kotrpc.generator.impl

import com.squareup.kotlinpoet.FunSpec
import io.ktor.client.HttpClient
import org.tywrapstudios.kotrpc.generator.KotRpcGenerator
import org.tywrapstudios.kotrpc.generator.data.JsonRpcRequest
import org.tywrapstudios.kotrpc.generator.input.MethodInputData

class MethodGenerator : KotRpcGenerator<MethodInputData, FunSpec> {
    override fun generate(input: MethodInputData): FunSpec {
        return FunSpec
            .builder(input.name)
            .receiver(HttpClient::class)
            .apply {
                for ((name, type) in input.params) {
                    addParameter(name, type)
                }
                addParameter("id", String::class)
            }
            .addStatement("val request = %T(jsonrpc = %S, method = %S, params = listOf(${input.params.joinToString(", ") { it.name }}), id = id)",
                JsonRpcRequest::class, "2.0", input.name)
            .returns(input.result.type)
            .build()
    }
}