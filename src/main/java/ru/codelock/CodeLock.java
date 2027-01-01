package ru.codelock;

import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.registry.GameRegistry.ObjectHolder;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = "codelock",
    name = "CodeLock",
    version = "1.0"
)
@EventBusSubscriber
public class CodeLock {

    public static Item CODE_LOCK;
    public static Item LOCKPICK;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
    }

    @SubscribeEvent
    public static void registerItems(
        RegistryEvent.Register<Item> event
    ) {
        CODE_LOCK = new Item()
            .setRegistryName("code_lock")
            .setUnlocalizedName("code_lock")
            .setCreativeTab(CreativeTabs.REDSTONE);

        LOCKPICK = new Item()
            .setRegistryName("lockpick")
            .setUnlocalizedName("lockpick")
            .setCreativeTab(CreativeTabs.TOOLS);

        event.getRegistry().register(CODE_LOCK);
        event.getRegistry().register(LOCKPICK);
    }
}
