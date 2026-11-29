package com.example.soulreaper;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;

/** 4枚のコマ画像をアニメーションして消える、黒い斬撃線 */
@Environment(EnvType.CLIENT)
public class SlashParticle extends SpriteBillboardParticle {
    private final SpriteProvider spriteProvider;

    protected SlashParticle(ClientWorld world, double x, double y, double z, SpriteProvider spriteProvider) {
        super(world, x, y, z);
        this.spriteProvider = spriteProvider;
        this.maxAge = 7;            // 表示時間(tick)
        this.scale = 0.9f;          // 大きさ(ブロック単位)
        this.gravityStrength = 0.0f;
        this.collidesWithWorld = false;
        // 線の向きをランダムに回転
        this.angle = this.random.nextFloat() * (float) Math.PI;
        this.prevAngle = this.angle;
        setSpriteForAge(spriteProvider);
    }

    @Override
    public void tick() {
        super.tick();
        setSpriteForAge(spriteProvider);
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider spriteProvider;

        public Factory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientWorld world,
                                       double x, double y, double z,
                                       double velocityX, double velocityY, double velocityZ) {
            return new SlashParticle(world, x, y, z, spriteProvider);
        }
    }
}
