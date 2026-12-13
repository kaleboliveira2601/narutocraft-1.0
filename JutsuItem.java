package br.com.ninjacraft;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class JutsuItem extends Item {
    public static final String CHAKRA_KEY = "ninjacraft_chakra";
    private final int cost;
    private final Technique technique;
    public enum Technique { RASENGAN, FIREBALL, CLONE, SUBSTITUTION, WATER_PRISON, TAIJUTSU }

    public JutsuItem(int cost, Technique technique, Properties properties) { super(properties); this.cost = cost; this.technique = technique; }

    @Override public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide) return InteractionResultHolder.success(stack);
        int chakra = player.getPersistentData().getInt(CHAKRA_KEY);
        if (chakra < cost) {
            player.displayClientMessage(Component.literal("Chakra insuficiente: " + chakra + "/100").withStyle(ChatFormatting.AQUA), true);
            return InteractionResultHolder.fail(stack);
        }
        player.getPersistentData().putInt(CHAKRA_KEY, chakra - cost);
        switch (technique) {
            case RASENGAN -> {
                AABB area = player.getBoundingBox().inflate(3.5);
                for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area, e -> e != player)) {
                    target.hurt(level.damageSources().playerAttack(player), 12.0F);
                    target.knockback(1.6, player.getX() - target.getX(), player.getZ() - target.getZ());
                }
                player.displayClientMessage(Component.literal("Rasengan!").withStyle(ChatFormatting.BLUE), true);
            }
            case FIREBALL -> {
                AABB area = player.getBoundingBox().inflate(6).move(player.getLookAngle().scale(3));
                for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, area, e -> e != player)) {
                    target.setSecondsOnFire(5);
                    target.hurt(level.damageSources().inFire(), 6.0F);
                }
                player.displayClientMessage(Component.literal("Katon: Gokakyu no Jutsu!").withStyle(ChatFormatting.GOLD), true);
            }
            case CLONE -> {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 160, 1));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 100, 0));
                player.displayClientMessage(Component.literal("Kage Bunshin no Jutsu!").withStyle(ChatFormatting.GRAY), true);
            }
            case SUBSTITUTION -> {
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 50, 0));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 2));
                player.displayClientMessage(Component.literal("Kawarimi no Jutsu!").withStyle(ChatFormatting.GREEN), true);
            }
            case WATER_PRISON -> {
                LivingEntity target = level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(7), e -> e != player && e.isAlive())
                        .stream().min(java.util.Comparator.comparingDouble(player::distanceToSqr)).orElse(null);
                if (target != null) {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 6));
                    target.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 100, 0));
                    target.hurt(level.damageSources().magic(), 5.0F);
                } else {
                    player.getPersistentData().putInt(CHAKRA_KEY, Math.min(100, player.getPersistentData().getInt(CHAKRA_KEY) + cost));
                    player.displayClientMessage(Component.literal("Nenhum alvo por perto.").withStyle(ChatFormatting.GRAY), true);
                }
                player.displayClientMessage(Component.literal("Suiton: Suirou no Jutsu!").withStyle(ChatFormatting.AQUA), true);
            }
            case TAIJUTSU -> {
                LivingEntity target = level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(3), e -> e != player && e.isAlive())
                        .stream().min(java.util.Comparator.comparingDouble(player::distanceToSqr)).orElse(null);
                if (target != null) {
                    target.hurt(level.damageSources().playerAttack(player), 7.0F);
                    target.knockback(0.65, player.getX() - target.getX(), player.getZ() - target.getZ());
                }
                player.displayClientMessage(Component.literal("Taijutsu!").withStyle(ChatFormatting.YELLOW), true);
            }
        }
        player.getCooldowns().addCooldown(this, 30);
        return InteractionResultHolder.consume(stack);
    }

    @Mod.EventBusSubscriber(modid = NinjaCraft.MOD_ID)
    public static class ChakraEvents {
        @SubscribeEvent public static void playerTick(TickEvent.PlayerTickEvent event) {
            if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 20 != 0) return;
            int chakra = player.getPersistentData().getInt(CHAKRA_KEY);
            if (chakra == 0 && !player.getPersistentData().contains(CHAKRA_KEY)) chakra = 100;
            else chakra = Math.min(100, chakra + 2);
            player.getPersistentData().putInt(CHAKRA_KEY, chakra);
            if (player.tickCount % 100 == 0) player.displayClientMessage(Component.literal("Chakra: " + chakra + "/100").withStyle(ChatFormatting.AQUA), true);
        }
    }
}
