package com.example.fitnessappnew.data.model

/**
 * Represents the complete response returned by the dashboard endpoint.
 *
 * The university API can return different property names depending on
 * the keypass. A map is therefore used to support dynamic entity fields.
 */
data class DashboardResponse(
    val entities: List<Map<String, Any>>,
    val entityTotal: Int
)