package org.tywrapstudios.kotrpc.client

import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcRequest
import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcResponse

interface JsonRpcClient {
    fun <T> call(body: JsonRpcRequest): JsonRpcResponse<T>
    fun notify(body: JsonRpcRequest)
}