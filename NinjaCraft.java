package br.com.ninjacraft;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraft.world.item.Rarity;

@Mod(NinjaCraft.MOD_ID)
public class NinjaCraft {
    public static final String MOD_ID = "ninjacraft";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);
    public static final RegistryObject<Item> KUNAI = ITEMS.register("kunai", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> SHURIKEN = ITEMS.register("shuriken", () -> new Item(new Item.Properties().stacksTo(32)));
    public static final RegistryObject<Item> CHAKRA_CRYSTAL = ITEMS.register("chakra_crystal", () -> new Item(new Item.Properties().rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> RASENGAN = ITEMS.register("rasengan", () -> new JutsuItem(25, JutsuItem.Technique.RASENGAN, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
    public static final RegistryObject<Item> FIREBALL_JUTSU = ITEMS.register("fireball_jutsu", () -> new JutsuItem(20, JutsuItem.Technique.FIREBALL, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> CLONE_JUTSU = ITEMS.register("clone_jutsu", () -> new JutsuItem(15, JutsuItem.Technique.CLONE, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> SUBSTITUTION_JUTSU = ITEMS.register("substitution_jutsu", () -> new JutsuItem(10, JutsuItem.Technique.SUBSTITUTION, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WATER_PRISON_JUTSU = ITEMS.register("water_prison_jutsu", () -> new JutsuItem(22, JutsuItem.Technique.WATER_PRISON, new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> TAIJUTSU = ITEMS.register("taijutsu", () -> new JutsuItem(8, JutsuItem.Technique.TAIJUTSU, new Item.Properties().stacksTo(1)));

    public NinjaCraft() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        bus.addListener(this::commonSetup);
        bus.addListener(this::addCreativeItems);
    }
    private void commonSetup(final FMLCommonSetupEvent event) { }
    private void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(KUNAI); event.accept(SHURIKEN);
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) event.accept(CHAKRA_CRYSTAL);
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(RASENGAN); event.accept(FIREBALL_JUTSU); event.accept(CLONE_JUTSU); event.accept(SUBSTITUTION_JUTSU);
            event.accept(WATER_PRISON_JUTSU); event.accept(TAIJUTSU);
        }
    }
}
