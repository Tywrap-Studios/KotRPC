package org.tywrapstudios.kotrpc.serialization.jsonrpc

data class JsonRpcRequest(
    val jsonrpc: String,
    val method: String,
    val params: List<Any> = emptyList(),
    val id: String
)
