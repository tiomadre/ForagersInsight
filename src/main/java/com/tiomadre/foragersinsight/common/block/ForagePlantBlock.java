package com.tiomadre.foragersinsight.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.BushBlock;

public final class ForagePlantBlock extends BushBlock {
    public static final MapCodec<ForagePlantBlock> CODEC = simpleCodec(ForagePlantBlock::new);

    public ForagePlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<ForagePlantBlock> codec() {
        return CODEC;
    }
}
