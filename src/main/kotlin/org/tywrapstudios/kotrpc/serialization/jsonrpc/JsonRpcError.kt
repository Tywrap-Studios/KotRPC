package org.tywrapstudios.kotrpc.serialization.jsonrpc

data class JsonRpcError(
    val code: Int,
    val message: String,
    val data: Any? = null
)
