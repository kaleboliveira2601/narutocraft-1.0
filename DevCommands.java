package br.com.ninjacraft;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = NinjaCraft.MOD_ID)
public final class DevCommands {
    private DevCommands() { }

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("ninjacraft")
                .requires(source -> source.hasPermission(2))
                .then(Commands.literal("teste").executes(context -> prepare(context.getSource(), false)))
                .then(Commands.literal("max").executes(context -> prepare(context.getSource(), true))));
    }

    private static int prepare(CommandSourceStack source, boolean max) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        player.getPersistentData().putInt(JutsuItem.CHAKRA_KEY, 100);
        player.getPersistentData().putInt("ninjacraft_stamina", 100);
        player.getPersistentData().putInt("ninjacraft_health_stat", max ? 100 : 10);
        player.getPersistentData().putInt("ninjacraft_attack_stat", max ? 100 : 10);
        player.getPersistentData().putInt("ninjacraft_defense_stat", max ? 100 : 10);
        player.getPersistentData().putInt("ninjacraft_intelligence_stat", max ? 100 : 10);
        player.getPersistentData().putInt("ninjacraft_speed_stat", max ? 100 : 10);
        if (max) {
            player.getPersistentData().putBoolean("ninjacraft_test_modes", true);
            give(player, NinjaCraft.RASENGAN); give(player, NinjaCraft.FIREBALL_JUTSU);
            give(player, NinjaCraft.CLONE_JUTSU); give(player, NinjaCraft.SUBSTITUTION_JUTSU);
            give(player, NinjaCraft.WATER_PRISON_JUTSU); give(player, NinjaCraft.TAIJUTSU);
        }
        player.displayClientMessage(Component.literal(max
                ? "NinjaCraft: status no máximo e jutsus de teste recebidos."
                : "NinjaCraft: chakra e estamina restaurados para o teste."), false);
        return 1;
    }

    private static void give(ServerPlayer player, RegistryObject<Item> item) {
        ItemStack stack = new ItemStack(item.get());
        if (!player.getInventory().add(stack)) player.drop(stack, false);
    }
}
