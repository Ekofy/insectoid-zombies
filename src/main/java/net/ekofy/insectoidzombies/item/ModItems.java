package net.ekofy.insectoidzombies.item;

import net.ekofy.insectoidzombies.InsectoidZombies;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(InsectoidZombies.MOD_ID);

    public static final DeferredItem<Item> CHITIN = ITEMS.register("chitin",() -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HEAVY_CHITIN = ITEMS.register("heavy_chitin",() -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
