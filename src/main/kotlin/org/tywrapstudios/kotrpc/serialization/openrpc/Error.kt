package org.tywrapstudios.kotrpc.serialization.openrpc

import kotlinx.serialization.Serializable

@Serializable
data class Error(
    val code: Int,
    val message: String,
    //TODO val data: ??
    // See: https://spec.open-rpc.org/#error-object
)
