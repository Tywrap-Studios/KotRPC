package org.tywrapstudios.kotrpc.openrpc

data class OpenRpc(
    val openrpc: String,
    val info: Info,
    val methods: List<Method>
)

data class Info(
    val title: String,
    val version: String
)