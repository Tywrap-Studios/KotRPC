package org.tywrapstudios.kotrpc.generator

interface KotRpcGenerator<T, S> {
    fun generate(input: T): S
}
