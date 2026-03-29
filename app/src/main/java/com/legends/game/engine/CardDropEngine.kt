package com.legends.game.engine

import com.legends.game.domain.model.CardRarity
import com.legends.game.domain.model.ChestRarity
import com.legends.game.domain.model.WeaponCard
import com.legends.game.domain.model.WeaponType
import javax.inject.Inject
import kotlin.random.Random

/**
 * Generates cards from chests and determines chest rarity from the circle level.
 *
 * Chest rarity weights by circle level (see GAME_SPEC.md §2.1):
 *   Level  1:  Common 90 / Rare  9 / Epic  1 / Legendary  0
 *   Level  5:  Common 70 / Rare 22 / Epic  7 / Legendary  1
 *   Level 10:  Common 50 / Rare 30 / Epic 15 / Legendary  5
 *   Level 20+: Common 30 / Rare 35 / Epic 25 / Legendary 10
 */
class CardDropEngine @Inject constructor() {

    // ── Chest rarity ────────────────────────────────────────────────────────

    fun rollChestRarity(circleLevel: Int): ChestRarity {
        val weights = chestWeights(circleLevel)
        val roll = Random.nextInt(100)
        return when {
            roll < weights[0] -> ChestRarity.COMMON
            roll < weights[0] + weights[1] -> ChestRarity.RARE
            roll < weights[0] + weights[1] + weights[2] -> ChestRarity.EPIC
            else -> ChestRarity.LEGENDARY
        }
    }

    private fun chestWeights(level: Int): IntArray = when {
        level >= 20 -> intArrayOf(30, 35, 25, 10)
        level >= 10 -> intArrayOf(50, 30, 15,  5)
        level >=  5 -> intArrayOf(70, 22,  7,  1)
        else        -> intArrayOf(90,  9,  1,  0)
    }

    // ── Card drop from chest ─────────────────────────────────────────────────

    fun openChest(chest: ChestRarity): WeaponCard {
        val rarity = cardRarityFromChest(chest)
        val type = WeaponType.entries.random()
        return WeaponCard(type = type, rarity = rarity)
    }

    private fun cardRarityFromChest(chest: ChestRarity): CardRarity = when (chest) {
        ChestRarity.COMMON    -> rollCardRarity(70, 25, 5, 0)
        ChestRarity.RARE      -> rollCardRarity(0,  70, 25, 5)
        ChestRarity.EPIC      -> rollCardRarity(0,   0, 80, 20)
        ChestRarity.LEGENDARY -> CardRarity.LEGENDARY
    }

    private fun rollCardRarity(
        common: Int, rare: Int, epic: Int, legendary: Int,
    ): CardRarity {
        val roll = Random.nextInt(100)
        return when {
            roll < common                    -> CardRarity.COMMON
            roll < common + rare             -> CardRarity.RARE
            roll < common + rare + epic      -> CardRarity.EPIC
            else                             -> CardRarity.LEGENDARY
        }
    }
}
