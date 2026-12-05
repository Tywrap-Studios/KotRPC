package org.tywrapstudios.kotrpc.generator.impl

import com.squareup.kotlinpoet.FunSpec
import org.tywrapstudios.kotrpc.generator.KotRpcGenerator
import org.tywrapstudios.kotrpc.generator.input.MethodInputData

class MethodGenerator : KotRpcGenerator<MethodInputData, FunSpec> {
    override fun generate(input: MethodInputData): FunSpec {
        return FunSpec
            .builder(input.name)
            .apply {
                for ((name, type) in input.params) {
                    addParameter(name, type)
                }
            }
            .build()
    }
}