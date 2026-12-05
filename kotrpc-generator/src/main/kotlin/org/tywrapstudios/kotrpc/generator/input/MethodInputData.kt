package org.tywrapstudios.kotrpc.generator.input

import kotlin.reflect.KClass

data class MethodInputData(
    val name: String,
    val params: List<ParamInputData>,
)

data class ParamInputData(
    val name: String,
    val type: KClass<*>,
)
