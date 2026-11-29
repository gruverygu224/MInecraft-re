package com.example.soulreaper;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModParticles {
    /** 攻撃が当たった場所に出る黒い斬撃線 */
    public static final SimpleParticleType SLASH = Registry.register(
            Registries.PARTICLE_TYPE,
            Identifier.of(SoulReaperMod.MOD_ID, "slash"),
            FabricParticleTypes.simple());

    public static void register() {
        // クラスを読み込ませて登録するだけ
    }
}
