package com.legends.game.engine.entity

import java.util.UUID

typealias EntityId = String

/**
 * Lightweight entity identifier for the Entity-Component System.
 * Components are stored externally in system-level maps keyed by EntityId.
 */
data class Entity(val id: EntityId = UUID.randomUUID().toString())
