package dev.csilman.rpgstats.dataattachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record RPGLeveling(double xp, int level, int attributePoints, int milestonePoints) {

    public static final Codec<RPGLeveling> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.DOUBLE.optionalFieldOf("xp", 0.0d).forGetter(RPGLeveling::xp),
                    Codec.INT.optionalFieldOf("level", 0).forGetter(RPGLeveling::level),
                    Codec.INT.optionalFieldOf("attributepoints", 0).forGetter(RPGLeveling::attributePoints),
                    Codec.INT.optionalFieldOf("milestoneattributes", 0).forGetter(RPGLeveling::milestonePoints)
            ).apply(instance, RPGLeveling::new)
    );

    public static final StreamCodec<ByteBuf, RPGLeveling> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.DOUBLE, RPGLeveling::xp,
                    ByteBufCodecs.VAR_INT, RPGLeveling::level,
                    ByteBufCodecs.VAR_INT, RPGLeveling::attributePoints,
                    ByteBufCodecs.VAR_INT, RPGLeveling::milestonePoints,
                    RPGLeveling::new
            );

}
