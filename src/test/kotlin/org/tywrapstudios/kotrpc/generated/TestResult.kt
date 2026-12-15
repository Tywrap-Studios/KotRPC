package org.tywrapstudios.kotrpc.generated

import kotlin.Int
import kotlin.String
import org.tywrapstudios.kotrpc.client.JsonRpcClient
import org.tywrapstudios.kotrpc.exception.ResponseError
import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcRequest

public fun JsonRpcClient.testMethod(
    test1: String,
    test2: String,
    id: String,
): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "testMethod", params = listOf(test1, test2), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}