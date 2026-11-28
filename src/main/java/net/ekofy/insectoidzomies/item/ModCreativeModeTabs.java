package net.ekofy.insectoidzomies.item;

import net.ekofy.insectoidzomies.InsectoidZombies;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;
import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, InsectoidZombies.MOD_ID);

    public static final Supplier<CreativeModeTab> INSECTOID_ZOMBIES_MAIN_TAB = CREATIVE_MODE_TAB.register("insectoid_zombies_main_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CHITIN.get()))
                    .title(Component.translatable("creativetab.insectoidzombies.insectoid_zombies_main"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.CHITIN);
                        output.accept(ModItems.HEAVY_CHITIN);

                    }).build());


    public static void register(IEventBus eventbus) {
        CREATIVE_MODE_TAB.register(eventbus);
    }


}