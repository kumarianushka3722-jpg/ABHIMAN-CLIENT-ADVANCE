package com.abhiman.anticheat.module;

import com.abhiman.anticheat.ABHimanAntiCheat;
import com.abhiman.anticheat.config.ModConfig;
import com.abhiman.anticheat.util.InventoryUtil;
import com.abhiman.anticheat.util.RotationUtil;
import com.abhiman.anticheat.util.TargetUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class AutoMacePvP extends Module {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final ModConfig config = ABHimanAntiCheat.config;
    private int lastMaceSlot = -1;
    private int previousSlot = -1;

    public AutoMacePvP() {
        super("Auto Mace PvP");
    }

    @Override
    public void onTick() {
        if (!config.autoMacePvPEnabled) return;
        if (mc.player == null || mc.world == null) return;

        ClientPlayerEntity player = mc.player;

        var target = TargetUtil.getClosestEntity(config.maceReach);
        if (target == null) {
            restoreSlot();
            return;
        }

        int maceSlot = InventoryUtil.findItem(Items.MACE);
        if (maceSlot == -1) {
            restoreSlot();
            return;
        }

        if (config.preciseAiming) {
            RotationUtil.lookAt(target);
        }

        if (player.getInventory().selectedSlot != maceSlot) {
            previousSlot = player.getInventory().selectedSlot;
            lastMaceSlot = maceSlot;
            player.getInventory().selectedSlot = maceSlot;
        }

        player.attackingTarget = target;
        mc.interactionManager.attackEntity(player, target);
    }

    private void restoreSlot() {
        if (lastMaceSlot != -1 && mc.player != null) {
            mc.player.getInventory().selectedSlot = previousSlot != -1 ? previousSlot : 0;
            lastMaceSlot = -1;
            previousSlot = -1;
        }
    }
}