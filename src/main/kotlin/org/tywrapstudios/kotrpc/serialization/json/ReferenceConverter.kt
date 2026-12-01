package org.tywrapstudios.kotrpc.serialization.json

import org.tywrapstudios.kotrpc.openrpc.OpenRpc

fun RefOf<JsonSchema>.resolve(root: OpenRpc): RefOf.Value<JsonSchema> {
    return when (this) {
        is RefOf.Value -> this
        is RefOf.Ref -> {
            val ref = this.ref.removePrefix("#/components/schemas/")
            val value = root.components!!.schemas[ref] ?: error("Reference $ref not found in components")
            RefOf.Value(value)
        }
    }
}