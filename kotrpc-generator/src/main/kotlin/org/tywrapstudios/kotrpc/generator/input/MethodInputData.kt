package org.tywrapstudios.kotrpc.generator.input

import org.tywrapstudios.kotrpc.serialization.openrpc.ContentDescriptor
import org.tywrapstudios.kotrpc.serialization.openrpc.Method
import org.tywrapstudios.kotrpc.serialization.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.serialization.json.resolve
import org.tywrapstudios.kotrpc.serialization.json.types.JsonType
import kotlin.reflect.KType
import kotlin.reflect.KTypeProjection
import kotlin.reflect.full.createType
import kotlin.reflect.typeOf

data class MethodInputData(
    val name: String,
    val params: List<ParamInputData>,
    val result: ResultInputData
) {

    private constructor(inter: InterMethodInputData, result: ResultInputData) : this(
        name = inter.name,
        params = inter.params,
        result = result
    )

    private data class InterMethodInputData(
        val name: String,
        val params: List<ParamInputData>
    )

    companion object {
        fun fromMethod(method: Method, root: OpenRpc): List<MethodInputData> {
            val inters = mutableListOf<InterMethodInputData>()
            val params = method.params.map { ParamInputData.fromContentDescriptor(it, root) }
            val results = method.result?.let { ResultInputData.fromContentDescriptor(it, root) } ?: listOf(
                ResultInputData(typeOf<Unit>())
            )

            if (params.isEmpty()) {
                inters.add(InterMethodInputData(method.name, emptyList()))
            } else {
                val paramCombinations = params.fold(listOf(emptyList<ParamInputData>())) { acc, paramList ->
                    acc.flatMap { existingCombination ->
                        paramList.map { newParam ->
                            existingCombination + newParam
                        }
                    }
                }
                paramCombinations.forEach { combination ->
                    inters.add(InterMethodInputData(method.name, combination))
                }
            }

            val list = mutableListOf<MethodInputData>()

            inters.forEach { inter ->
                results.forEach { result ->
                    list.add(MethodInputData(inter, result))
                }
            }

            return list
        }
    }
}

data class ParamInputData(
    val name: String,
    val type: KType,
) {
    companion object {
        fun fromContentDescriptor(descriptor: ContentDescriptor, root: OpenRpc): List<ParamInputData> {
            val schema = descriptor.schema.resolve(root).value
            return schema.type.getTypes().flatMap {
                if (it is JsonType.JsonArray) {
                    schema.items!!.resolve(root).value.type.getTypes().map { item ->
                        val projection = KTypeProjection.invariant(item.type)
                        ParamInputData(
                            descriptor.name,
                            List::class.createType(listOf(projection))
                        )
                    }
                } else {
                    listOf(ParamInputData(
                        descriptor.name,
                        it.type
                    ))
                }
            }
        }
    }
}

data class ResultInputData(
    val type: KType,
) {
    companion object {
        fun fromContentDescriptor(descriptor: ContentDescriptor, root: OpenRpc): List<ResultInputData> {
            val schema = descriptor.schema.resolve(root).value
            return schema.type.getTypes().flatMap {
                if (it is JsonType.JsonArray) {
                    schema.items!!.resolve(root).value.type.getTypes().map { item ->
                        val projection = KTypeProjection.invariant(item.type)
                        ResultInputData(
                            List::class.createType(listOf(projection))
                        )
                    }
                } else {
                    listOf(ResultInputData(
                        it.type
                    ))
                }
            }
        }
    }
}
