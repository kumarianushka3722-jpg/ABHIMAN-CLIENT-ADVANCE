package com.abhiman.anticheat.util;

import com.abhiman.anticheat.ABHimanAntiCheat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public class TargetUtil {
    public static Entity getClosestEntity(double reach) {
        var mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return null;

        ClientPlayerEntity player = mc.player;
        Vec3d playerPos = player.getPos();
        Entity closest = null;
        double closestDist = reach;

        for (Entity entity : mc.world.getEntities()) {
            if (entity == player) continue;
            if (!(entity instanceof LivingEntity)) continue;
            if (!entity.isAlive()) continue;

            double dist = entity.distanceTo(player);
            if (dist < closestDist) {
                closestDist = dist;
                closest = entity;
            }
        }

        return closest;
    }
}