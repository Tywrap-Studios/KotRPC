package org.tywrapstudios.kotrpc.serialization.openrpc

import kotlinx.serialization.Serializable

@Serializable
data class OpenRpc(
    val openrpc: String,
    val info: Info,
    val methods: List<Method>,
    val components: Components = Components()
)

@Serializable
data class Info(
    val title: String,
    val version: String
)