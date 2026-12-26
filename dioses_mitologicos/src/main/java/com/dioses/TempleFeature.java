package com.dioses;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class TempleFeature extends Feature<NoneFeatureConfiguration> {
    public static final int R = 11;
    public static final int HEIGHT = 12;
    private final God god;

    /** Con {@code god} nulo se elige uno al azar. */
    public TempleFeature(God god) {
        super(NoneFeatureConfiguration.CODEC);
        this.god = god;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        God chosen = god != null ? god : Gods.ALL.get(context.random().nextInt(Gods.ALL.size()));
        return build(context.level(), context.origin().below(), chosen, context.random());
    }

    public static boolean build(WorldGenLevel level, BlockPos center, God god, RandomSource random) {
        if (center.getY() < level.getMinBuildHeight() + 5
                || center.getY() + HEIGHT + R + 3 >= level.getMaxBuildHeight()) return false;
        BlockState floor = god.floor().defaultBlockState();
        BlockState wall = god.wall().defaultBlockState();
        BlockState accent = god.accent().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();

        for (int x = -R; x <= R; x++) {
            for (int z = -R; z <= R; z++) {
                boolean edge = Math.abs(x) == R || Math.abs(z) == R;
                boolean column = (Math.abs(x) == R - 4 && Math.floorMod(z, 4) == 3)
                        || (z == R && Math.floorMod(x, 4) == 3);
                for (int y = -3; y < 0; y++) {
                    BlockPos under = center.offset(x, y, z);
                    if (level.getBlockState(under).canBeReplaced()) level.setBlock(under, wall, 2);
                }
                level.setBlock(center.offset(x, 0, z), x == 0 || Math.max(Math.abs(x), Math.abs(z)) == 5 ? accent : floor, 2);
                for (int y = 1; y < HEIGHT; y++) {
                    BlockState state = air;
                    if (edge && !(z == R && Math.abs(x) <= 2 && y <= 5)) state = y == HEIGHT - 1 ? accent : wall;
                    if (column) state = accent;
                    level.setBlock(center.offset(x, y, z), state, 2);
                }
                level.setBlock(center.offset(x, HEIGHT, z), wall, 2);
                roof(level, center, god, x, z);
            }
        }

        for (int x : new int[] { -4, 4 }) {
            for (int z : new int[] { -4, 4 }) {
                level.setBlock(center.offset(x, HEIGHT, z), Blocks.SEA_LANTERN.defaultBlockState(), 2);
            }
        }
        // estrado al fondo
        for (int x = -3; x <= 3; x++) {
            for (int z = -R + 1; z <= -R + 3; z++) level.setBlock(center.offset(x, 1, z), accent, 2);
        }

        level.setBlock(center, Dioses.ALTAR.get().defaultBlockState(), 2);
        if (level.getBlockEntity(center) instanceof AltarBlockEntity altar) altar.setGod(god.id());
        return true;
    }

    private static void roof(WorldGenLevel level, BlockPos center, God god, int x, int z) {
        int edge = R - Math.max(Math.abs(x), Math.abs(z));
        int rise = switch (god.roof()) {
            case GABLE -> (R - Math.abs(x)) / 2 + 1;
            case PYRAMID -> edge + 1;
            case STEPS -> (edge / 3 + 1) * 2;
            case FLAT -> (x + z) % 2 == 0 && edge == 0 ? 2 : 0;
        };
        for (int y = 1; y <= rise; y++) {
            boolean surface = y == rise || god.roof() == God.Roof.STEPS && y == rise - 1;
            boolean front = god.roof() == God.Roof.GABLE && Math.abs(z) == R;
            if (surface || front) {
                level.setBlock(center.offset(x, HEIGHT + y, z),
                        (y == rise ? god.accent() : god.wall()).defaultBlockState(), 2);
            }
        }
    }
}
