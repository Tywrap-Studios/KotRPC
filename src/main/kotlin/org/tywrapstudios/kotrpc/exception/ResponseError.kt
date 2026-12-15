package org.tywrapstudios.kotrpc.exception

import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcError

class ResponseError(
    val error: JsonRpcError
) : Error(
    "JSON-RPC server responded with error code ${error.code}: ${error.message}"
)