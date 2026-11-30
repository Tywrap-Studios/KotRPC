package org.tywrapstudios.kotrpc.serialization.json

import org.tywrapstudios.kotrpc.openrpc.OpenRpc
import org.tywrapstudios.kotrpc.openrpc.Schema

fun RefOf<Schema>.resolve(root: OpenRpc): RefOf.Value<Schema> {
    return when (this) {
        is RefOf.Value -> this
        is RefOf.Ref -> {
            val ref = this.ref.removePrefix("#/components/schemas/")
            val value = root.components!!.schemas[ref] ?: error("Reference $ref not found in components")
            RefOf.Value(value)
        }
    }
}