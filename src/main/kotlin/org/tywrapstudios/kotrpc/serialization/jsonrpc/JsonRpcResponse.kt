package org.tywrapstudios.kotrpc.serialization.jsonrpc

data class JsonRpcResponse<T>(
    val jsonrpc: String,
    val result: T? = null,
    val error: JsonRpcError? = null,
    val id: String
)
