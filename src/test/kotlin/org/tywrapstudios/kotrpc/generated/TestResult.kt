// ### This file is GENERATED. Do not edit. ###
package org.tywrapstudios.kotrpc.generated

import kotlin.Any
import kotlin.Boolean
import kotlin.Int
import kotlin.String
import kotlin.collections.List
import org.tywrapstudios.kotrpc.client.JsonRpcClient
import org.tywrapstudios.kotrpc.exception.ResponseError
import org.tywrapstudios.kotrpc.serialization.jsonrpc.JsonRpcRequest

public fun JsonRpcClient.minecraft_allowlist(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:allowlist", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_allowlist_set(players: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:allowlist/set", params = listOf(players), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_allowlist_add(add: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:allowlist/add", params = listOf(add), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_allowlist_remove(remove: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:allowlist/remove", params = listOf(remove), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_allowlist_clear(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:allowlist/clear", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_bans(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:bans", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_bans_set(bans: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:bans/set", params = listOf(bans), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_bans_add(add: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:bans/add", params = listOf(add), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_bans_remove(remove: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:bans/remove", params = listOf(remove), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_bans_clear(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:bans/clear", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_ip_bans(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:ip_bans", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_ip_bans_set(banlist: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:ip_bans/set", params = listOf(banlist), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_ip_bans_add(add: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:ip_bans/add", params = listOf(add), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_ip_bans_remove(ip: List<String>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:ip_bans/remove", params = listOf(ip), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_ip_bans_clear(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:ip_bans/clear", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_players(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:players", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_players_kick(kick: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:players/kick", params = listOf(kick), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_operators(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:operators", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_operators_set(operators: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:operators/set", params = listOf(operators), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_operators_add(add: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:operators/add", params = listOf(add), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_operators_remove(remove: List<Any>, id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:operators/remove", params = listOf(remove), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_operators_clear(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:operators/clear", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_server_status(id: String): Any {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:server/status", params = listOf(), id = id)
    val response = call<Any>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_server_save(flush: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:server/save", params = listOf(flush), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_server_stop(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:server/stop", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_server_system_message(message: Any, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:server/system_message", params = listOf(message), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_autosave(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/autosave", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_autosave_set(enable: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/autosave/set", params = listOf(enable), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_difficulty(id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/difficulty", params = listOf(), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_difficulty_set(difficulty: String, id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/difficulty/set", params = listOf(difficulty), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_enforce_allowlist(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/enforce_allowlist", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_enforce_allowlist_set(enforce: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/enforce_allowlist/set", params = listOf(enforce), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_use_allowlist(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/use_allowlist", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_use_allowlist_set(use: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/use_allowlist/set", params = listOf(use), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_max_players(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/max_players", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_max_players_set(max: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/max_players/set", params = listOf(max), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_pause_when_empty_seconds(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/pause_when_empty_seconds", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_pause_when_empty_seconds_set(seconds: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/pause_when_empty_seconds/set", params = listOf(seconds), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_player_idle_timeout(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/player_idle_timeout", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_player_idle_timeout_set(seconds: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/player_idle_timeout/set", params = listOf(seconds), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_allow_flight(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/allow_flight", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_allow_flight_set(allow: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/allow_flight/set", params = listOf(allow), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_motd(id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/motd", params = listOf(), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_motd_set(message: String, id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/motd/set", params = listOf(message), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_spawn_protection_radius(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/spawn_protection_radius", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_spawn_protection_radius_set(radius: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/spawn_protection_radius/set", params = listOf(radius), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_force_game_mode(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/force_game_mode", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_force_game_mode_set(force: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/force_game_mode/set", params = listOf(force), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_game_mode(id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/game_mode", params = listOf(), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_game_mode_set(mode: String, id: String): String {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/game_mode/set", params = listOf(mode), id = id)
    val response = call<String>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_view_distance(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/view_distance", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_view_distance_set(distance: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/view_distance/set", params = listOf(distance), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_simulation_distance(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/simulation_distance", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_simulation_distance_set(distance: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/simulation_distance/set", params = listOf(distance), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_accept_transfers(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/accept_transfers", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_accept_transfers_set(accept: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/accept_transfers/set", params = listOf(accept), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_status_heartbeat_interval(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/status_heartbeat_interval", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_status_heartbeat_interval_set(seconds: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/status_heartbeat_interval/set", params = listOf(seconds), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_operator_user_permission_level(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/operator_user_permission_level", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_operator_user_permission_level_set(level: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/operator_user_permission_level/set", params = listOf(level), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_hide_online_players(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/hide_online_players", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_hide_online_players_set(hide: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/hide_online_players/set", params = listOf(hide), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_status_replies(id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/status_replies", params = listOf(), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_status_replies_set(enable: Boolean, id: String): Boolean {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/status_replies/set", params = listOf(enable), id = id)
    val response = call<Boolean>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_entity_broadcast_range(id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/entity_broadcast_range", params = listOf(), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_serversettings_entity_broadcast_range_set(percentage_points: Int, id: String): Int {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:serversettings/entity_broadcast_range/set", params = listOf(percentage_points), id = id)
    val response = call<Int>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_gamerules(id: String): List<Any> {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:gamerules", params = listOf(), id = id)
    val response = call<List<Any>>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_gamerules_update(gamerule: Any, id: String): Any {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:gamerules/update", params = listOf(gamerule), id = id)
    val response = call<Any>(request)
    if (response.error != null) {
        throw ResponseError(response.error)
    } else {
        return response.result!!
    }
}

public fun JsonRpcClient.minecraft_notification_server_started(id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/started", params = listOf(), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_server_stopping(id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/stopping", params = listOf(), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_server_saving(id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/saving", params = listOf(), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_server_saved(id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/saved", params = listOf(), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_server_activity(id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/activity", params = listOf(), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_players_joined(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/players/joined", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_players_left(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/players/left", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_operators_added(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/operators/added", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_operators_removed(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/operators/removed", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_allowlist_added(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/allowlist/added", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_allowlist_removed(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/allowlist/removed", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_ip_bans_added(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/ip_bans/added", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_ip_bans_removed(player: String, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/ip_bans/removed", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_bans_added(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/bans/added", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_bans_removed(player: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/bans/removed", params = listOf(player), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_gamerules_updated(gamerule: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/gamerules/updated", params = listOf(gamerule), id = id)
    notify(request)
}

public fun JsonRpcClient.minecraft_notification_server_status(status: Any, id: String) {
    val request = JsonRpcRequest(jsonrpc = "2.0", method = "minecraft:notification/server/status", params = listOf(status), id = id)
    notify(request)
}
