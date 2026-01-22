package me.jfenn.bingo.api

import me.jfenn.bingo.api.provider.IInventoryProvider

interface IExtensionManager {
    fun registerInventoryProvider(provider: IInventoryProvider)
    fun unregisterInventoryProvider(provider: IInventoryProvider)
}
