package me.jfenn.bingo.impl.player

import me.jfenn.bingo.platform.inventory.IContainerItemView
import me.jfenn.bingo.platform.player.IInventory
import net.minecraft.inventory.Inventory

class InventoryImpl(
    val inventory: Inventory,
) : IInventory {
    override fun allStackViews(): Sequence<IContainerItemView> {
        TODO("Not yet implemented")
    }
}