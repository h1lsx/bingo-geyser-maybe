package me.jfenn.bingo.platform.player

import me.jfenn.bingo.platform.inventory.IContainerItemView
import me.jfenn.bingo.platform.item.IItemStack
import net.minecraft.inventory.Inventory

interface IInventory {
    fun allStackViews(): Sequence<IContainerItemView>
    fun allStacks(): Sequence<IItemStack> = allStackViews().map { it.stack }
}

interface IInventoryFactory {
    fun create(inventory: Inventory): IInventory
}
