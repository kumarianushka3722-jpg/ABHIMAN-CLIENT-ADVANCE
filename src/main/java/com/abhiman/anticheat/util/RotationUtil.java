package com.abhiman.anticheat.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class RotationUtil {
    public static void lookAt(Entity target) {
        var mc = MinecraftClient.getInstance();
        if (mc.player == null || target == null) return;

        Vec3d playerEyes = mc.player.getEyePos();
        Vec3d targetPos = target.getPos().add(0, target.getHeight() / 2.0, 0);

        double diffX = targetPos.x - playerEyes.x;
        double diffY = targetPos.y - playerEyes.y;
        double diffZ = targetPos.z - playerEyes.z;

        double dist = Math.sqrt(diffX * diffX + diffZ * diffZ);
        float yaw = (float) (Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0);
        float pitch = (float) (-Math.toDegrees(Math.atan2(diffY, dist)));

        mc.player.setYaw(wrapDegrees(yaw));
        mc.player.setPitch(wrapDegrees(pitch));
    }

    private static float wrapDegrees(float angle) {
        while (angle <= -180.0f) angle += 360.0f;
        while (angle > 180.0f) angle -= 360.0f;
        return angle;
    }
}