package com.abhiman.anticheat.module;

import com.abhiman.anticheat.ABHimanAntiCheat;
import com.abhiman.anticheat.config.ModConfig;
import com.abhiman.anticheat.util.RotationUtil;
import com.abhiman.anticheat.util.TargetUtil;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class AutoCPvP extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final ModConfig config = ABHimanAntiCheat.config;
    private long lastActionTime = 0;
    private int state = 0;
    private int lastSlot = -1;
    private int obsidianSlot = -1;
    private int crystalSlot = -1;

    public AutoCPvP() {
        super("Auto CPvP");
    }

    @Override
    public void onTick() {
        if (!config.autoCPvPEnabled) return;
        if (mc.player == null || mc.world == null) return;

        ClientPlayerEntity player = mc.player;
        var target = TargetUtil.getClosestEntity(config.cpvpReach);
        if (target == null) {
            resetState();
            return;
        }

        long now = System.currentTimeMillis();

        switch (state) {
            case 0:
                if (now - lastActionTime >= 100) {
                    RotationUtil.lookAt(target);
                    player.attackingTarget = target;
                    mc.interactionManager.attackEntity(player, target);
                    lastActionTime = now;
                    state = 1;
                }
                break;
            case 1:
                if (now - lastActionTime >= 100) {
                    if (target.isOnGround() == false) {
                        obsidianSlot = findItem(Blocks.OBSIDIAN.asItem());
                        if (obsidianSlot != -1) {
                            lastSlot = player.getInventory().selectedSlot;
                            player.getInventory().selectedSlot = obsidianSlot;
                            BlockPos placePos = target.getBlockPos().add(0, 1, 0);
                            mc.interactionManager.interactBlock(player, mc.world, hand -> net.minecraft.util.Hand.MAIN_HAND, placePos, net.minecraft.util.math.Direction.UP, Vec3d.of(placePos));
                            lastActionTime = now;
                            state = 2;
                        } else {
                            state = 3;
                        }
                    } else {
                        state = 3;
                    }
                }
                break;
            case 2:
                if (now - lastActionTime >= 100) {
                    crystalSlot = findItem(Items.END_CRYSTAL);
                    if (crystalSlot != -1) {
                        player.getInventory().selectedSlot = crystalSlot;
                        BlockPos crystalPos = target.getBlockPos().add(0, 1, 0);
                        mc.interactionManager.interactBlock(player, mc.world, hand -> net.minecraft.util.Hand.MAIN_HAND, crystalPos, net.minecraft.util.math.Direction.UP, Vec3d.of(crystalPos));
                        lastActionTime = now;
                        state = 3;
                    } else {
                        state = 3;
                    }
                }
                break;
            case 3:
                if (now - lastActionTime >= config.cpvpDetonateDelay) {
                    detonateCrystals();
                    lastActionTime = now;
                    state = 4;
                }
                break;
            case 4:
                if (now - lastActionTime >= 200) {
                    resetState();
                }
                break;
        }
    }

    private void detonateCrystals() {
        if (mc.world == null) return;
        var crystals = mc.world.getEntitiesByClass(net.minecraft.entity.decoration.EndCrystalEntity.class,
            mc.player.getBoundingBox().expand(10, 10, 10),
            e -> true);
        for (var crystal : crystals) {
            crystal.discard();
        }
    }

    private int findItem(Item item) {
        if (mc.player == null) return -1;
        for (int i = 0; i < 9; i++) {
            var stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() == item) {
                return i;
            }
        }
        return -1;
    }

    private void resetState() {
        state = 0;
        lastActionTime = 0;
        if (lastSlot != -1 && mc.player != null) {
            mc.player.getInventory().selectedSlot = lastSlot;
            lastSlot = -1;
        }
        obsidianSlot = -1;
        crystalSlot = -1;
    }
}