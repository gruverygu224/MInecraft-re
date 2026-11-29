package com.example.soulreaper;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.random.Random;

public class SoulEffects {
    // ===== 調整用の設定 =====
    /** 即死成功時に大きな斜め線へ切り替えるか(false なら通常の線のまま) */
    public static final boolean KILL_SLASH_ENABLED = true;
    /** 前のヒットからこのtick数以内なら「連打」扱い(20tick = 1秒) */
    public static final int COMBO_WINDOW_TICKS = 10;
    /** 連打時に一度に出す線の最大本数 */
    public static final int COMBO_MAX_LINES = 5;

    // プレイヤーごとの [最後にヒットしたtick, 連続ヒット数]
    private static final Map<UUID, long[]> COMBO = new HashMap<>();

    /** ヒットを記録して、連続ヒット数(1=単発)を返す */
    public static int registerHit(ServerWorld world, PlayerEntity player) {
        long now = world.getTime();
        long[] state = COMBO.computeIfAbsent(player.getUuid(), k -> new long[] {-1000L, 0L});
        if (now - state[0] <= COMBO_WINDOW_TICKS) {
            state[1]++;
        } else {
            state[1] = 1;
        }
        state[0] = now;
        if (COMBO.size() > 64) {
            COMBO.values().removeIf(v -> now - v[0] > 200);
        }
        return (int) state[1];
    }

    public static void spawnHitEffect(ServerWorld world, LivingEntity target, int combo, boolean instantKill) {
        double x = target.getX();
        double y = target.getBodyY(0.5);
        double z = target.getZ();

        // 即死成功: 大きな斜め線
        if (instantKill && KILL_SLASH_ENABLED) {
            world.spawnParticles(ModParticles.KILL_SLASH, x, y, z, 1, 0.0, 0.0, 0.0, 0.0);
            return;
        }

        Random random = world.random;
        if (combo <= 1) {
            // 1回振る: 大きめの線を1本、ゆっくり(約0.45秒)
            float angle = (random.nextFloat() - 0.5f) * 0.3f;
            spawnSlash(world, x, y, z, angle, 1.15f, 9);
        } else {
            // 連打: 小さく素早い線を、連続数に応じて本数を増やす(最大 COMBO_MAX_LINES)
            int lines = Math.min(combo, COMBO_MAX_LINES);
            for (int i = 0; i < lines; i++) {
                double px = x + (random.nextDouble() - 0.5) * 0.6;
                double py = y + (random.nextDouble() - 0.5) * 0.6;
                double pz = z + (random.nextDouble() - 0.5) * 0.6;
                float angle = random.nextFloat() * (float) Math.PI;
                float scale = 0.55f + random.nextFloat() * 0.3f;
                spawnSlash(world, px, py, pz, angle, scale, 4);
            }
        }
    }

    /**
     * count=0 で送ると、offset がそのまま速度としてクライアントに届く仕様を利用して
     * 「向き(rad), 大きさ, 表示tick」をパーティクルに渡す。
     */
    private static void spawnSlash(ServerWorld world, double x, double y, double z,
                                   float angle, float scale, int lifeTicks) {
        world.spawnParticles(ModParticles.SLASH, x, y, z, 0, angle, scale, lifeTicks, 1.0);
    }
}
