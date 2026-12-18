package org.tywrapstudios.kotrpc.generator.impl

import com.squareup.kotlinpoet.FunSpec
import com.squareup.kotlinpoet.asTypeName
import org.tywrapstudios.kotrpc.client.JsonRpcClient
import org.tywrapstudios.kotrpc.exception.ResponseError
import org.tywrapstudios.kotrpc.generator.KotRpcGenerator
import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcRequest
import org.tywrapstudios.kotrpc.generator.input.MethodInputData
import kotlin.reflect.typeOf

class MethodGenerator : KotRpcGenerator<MethodInputData, FunSpec> {
    override fun generate(input: MethodInputData): FunSpec {
        return FunSpec
            .builder(input.name.replace("([.;\\[\\]/<>:\\\\])".toRegex(), "_"))
            .receiver(JsonRpcClient::class)
            .apply {
                for ((name, type) in input.params) {
                    addParameter(name, type.asTypeName())
                }
                addParameter("id", String::class)
            }
            .addStatement("val request = %T(jsonrpc = %S, method = %S, params = listOf(${input.params.joinToString(", ") { it.name }}), id = id)",
                JsonRpcRequest::class, "2.0", input.name)
            .apply {
                if (input.result.type == typeOf<Unit>()) {
                    addStatement("notify(request)")
                } else {
                    addStatement("val response = call<%T>(request)", input.result.type.asTypeName())
                    beginControlFlow("if (response.error != null)")
                    addStatement("throw %T(response.error)", ResponseError::class)
                    nextControlFlow("else")
                    addStatement("return response.result!!")
                    endControlFlow()
                }
            }
            .returns(input.result.type.asTypeName())
            .build()
    }
}