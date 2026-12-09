package com.tiomadre.foragersinsight.data.client;

import net.minecraft.core.registries.Registries;

import com.tiomadre.foragersinsight.common.block.*;
import com.tiomadre.foragersinsight.common.block.feasts.RainbowSandwichFeastBlock;
import com.tiomadre.foragersinsight.common.block.feasts.SliceableCakeBlock;
import com.tiomadre.foragersinsight.core.ForagersInsight;
import com.tiomadre.foragersinsight.core.registry.FIItems;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.*;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.MushroomColonyBlock;
import com.mojang.datafixers.util.Pair;

import static com.tiomadre.foragersinsight.core.registry.FIBlocks.*;

public class FIBlockStates extends FIBlockStatesHelper {
    public FIBlockStates(GatherDataEvent e) {
        super(e.getGenerator().getPackOutput(), ForagersInsight.MOD_ID, e.getExistingFileHelper());
    }
    @Override
    protected void registerStatesAndModels() {
        //Cakes and Feasts
        this.sliceableCake();
        this.rainbowSandwichFeast();

        //Flower Crops
        this.RoseCrop(ROSE_CROP);
        this.RoselleCrop(ROSELLE_CROP);
        this.age5Crop(DANDELION_BUSH, FIItems.DANDELION_ROOT);
        this.age5Crop(POPPY_BUSH, FIItems.POPPY_SEEDS);

        //Crates and Sacks
        this.crateBlock(APPLE_CRATE);
        this.sackBlock(BLACK_ACORN_SACK);
        this.sackBlock(ROSE_HIP_SACK);
        this.sackBlock(ROSELLE_CALYX_SACK);
        this.sackBlock(SPRUCE_TIPS_SACK);
        this.sackBlock(POPPY_SEEDS_SACK);
        this.sackBlock(DANDELION_ROOT_SACK);
        this.slabBlock((SlabBlock) LILAC_BLOOM_CRATE.get(), modTexture("lilac_bloom_crate_side"), modTexture("lilac_bloom_crate_bottom"), modTexture("lilac_bloom_crate_top"));
        this.slabBlock((SlabBlock) BLEWIT_CRATE.get(), modTexture("blewit_mushroom_crate_side"), modTexture("blewit_mushroom_crate_bottom"), modTexture("blewit_mushroom_crate_top"));
        this.crateBlock(TINDER_CONK_CRATE);
        //Saplings and Tree Stuff
        this.bountifulLeaves(BOUNTIFUL_OAK_LEAVES, Blocks.OAK_LEAVES);
        this.bountifulLeaves(BOUNTIFUL_DARK_OAK_LEAVES, Blocks.DARK_OAK_LEAVES);
        this.bountifulLeaves(BOUNTIFUL_SPRUCE_LEAVES, Blocks.SPRUCE_LEAVES);
        this.spruceTipBlock();
        this.axisBlock((RotatedPillarBlock) SAPPY_BIRCH_LOG.get(), modTexture("sappy_birch_log"), mcLoc("block/birch_log_top"));
        this.blockItem(SAPPY_BIRCH_LOG.get());
        this.axisBlock((RotatedPillarBlock) STRIPPED_SAPPY_BIRCH_LOG.get(), modTexture("stripped_sappy_birch_log"), mcLoc("block/stripped_birch_log_top"));
        this.blockItem(STRIPPED_SAPPY_BIRCH_LOG.get());
        this.bountifulLeaves(LILAC_LEAVES, Blocks.OAK_LEAVES);
        this.bountifulLeaves(BLOSSOMING_LILAC_LEAVES, Blocks.OAK_LEAVES);
        this.thinLogBlock(LILAC_LOG, modTexture("lilac_log"), modTexture("lilac_log_top"));
        this.thinLogBlock(STRIPPED_LILAC_LOG, modTexture("stripped_lilac_log"), modTexture("stripped_lilac_log_top"));
        this.hollowLogBlock();
        this.hangingLilacLeavesBlock();

        //Wood Stuff
        this.simpleBlock(LILAC_PLANKS.get(), this.models().cubeAll(name(LILAC_PLANKS.get()), modTexture("lilac_planks")));
        this.blockItem(LILAC_PLANKS.get());
        this.stairsBlock((StairBlock) LILAC_STAIRS.get(), modTexture("lilac_planks"));
        this.blockItem(LILAC_STAIRS.get());
        this.slabBlock((SlabBlock) LILAC_SLAB.get(), modTexture("lilac_planks"), modTexture("lilac_planks"), modTexture("lilac_planks"));
        this.fenceBlock((FenceBlock) LILAC_FENCE.get(), modTexture("lilac_planks"));
        this.itemModels().withExistingParent(name(LILAC_FENCE.get()), mcLoc("block/fence_inventory"))
                .texture("texture", modTexture("lilac_planks"));
        this.fenceGateBlock((FenceGateBlock) LILAC_FENCE_GATE.get(), modTexture("lilac_planks"));
        this.blockItem(LILAC_FENCE_GATE.get());
        this.doorBlockWithRenderType((DoorBlock) LILAC_DOOR.get(), modTexture("lilac_door_bottom"), modTexture("lilac_door_top"), "cutout");
        this.itemModels().withExistingParent(name(LILAC_DOOR.get()), mcLoc("item/generated"))
                .texture("layer0", modLoc("item/lilac_door"));
        this.trapdoorBlockWithRenderType((TrapDoorBlock) LILAC_TRAPDOOR.get(), modTexture("lilac_trapdoor"), true, "cutout");
        this.itemModels().withExistingParent(name(LILAC_TRAPDOOR.get()), modLoc("block/lilac_trapdoor_bottom"));
        this.pressurePlateBlock((PressurePlateBlock) LILAC_PRESSURE_PLATE.get(), modTexture("lilac_planks"));
        this.blockItem(LILAC_PRESSURE_PLATE.get());
        this.buttonBlock((ButtonBlock) LILAC_BUTTON.get(), modTexture("lilac_planks"));
        this.itemModels().withExistingParent(name(LILAC_BUTTON.get()), mcLoc("block/button_inventory"))
                .texture("texture", modTexture("lilac_planks"));
        this.signBlocks(LILAC_PLANKS, Pair.of(LILAC_SIGN, LILAC_WALL_SIGN));
        this.hangingSignBlocks(STRIPPED_LILAC_LOG, Pair.of(LILAC_HANGING_SIGN, LILAC_WALL_HANGING_SIGN));
        this.itemModels().getBuilder(FIItems.LILAC_SIGN.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/generated")))
                .texture("layer0", modLoc("item/lilac_sign"));
        this.itemModels().getBuilder(FIItems.LILAC_HANGING_SIGN.getId().getPath())
                .parent(new ModelFile.UncheckedModelFile(mcLoc("item/generated")))
                .texture("layer0", modLoc("item/lilac_hanging_sign"));

        this.cabinetBlock(LILAC_CABINET);

        //Condensed
        this.condensedDirt();
        this.condensedSand();

        //Foliage Mats
        this.matBlock(SCATTERED_LILAC_BLOOM_MAT, "scattered_lilac_blooms");
        this.matBlock(SCATTERED_ROSE_PETAL_MAT, "scattered_rose_petals");
        this.matBlock(SCATTERED_ROSELLE_PETAL_MAT, "scattered_roselle_petals");
        this.matBlock(SCATTERED_SPRUCE_TIP_MAT, "scattered_spruce_tips");
        this.matBlock(SCATTERED_STRAW_MAT, "scattered_straw");
        this.matBlock(DENSE_LILAC_BLOOM_MAT, "dense_lilac_blooms");
        this.matBlock(DENSE_SPRUCE_TIP_MAT, "dense_spruce_tips");
        this.matBlock(DENSE_ROSE_PETAL_MAT, "dense_rose_petals");
        this.matBlock(DENSE_ROSELLE_PETAL_MAT, "dense_roselle_petals");
        this.matBlock(DENSE_STRAW_MAT, "dense_straw");


        //Diffuser n Tapper
        this.diffuserBlock();
        this.tapperBlock();

        //Wildflowers
        this.crossCutout(STOUT_BEACH_ROSE_BUSH);
        this.doubleCrossCutout(ROSELLE_BUSH);
        this.doubleCrossCutout(TALL_BEACH_ROSE_BUSH);
        this.simpleBlock(WOODLAND_FERN.get(), this.models().withExistingParent(name(WOODLAND_FERN.get()), mcLoc("block/tinted_cross")).texture("cross", modTexture("woodland_fern")).renderType("cutout"));
        this.simpleBlock(GHOST_PIPE.get(), this.models().cross(name(GHOST_PIPE.get()), modTexture("ghost_pipe")).renderType("cutout_mipped"));
        this.simpleBlock(SKUNK_CABBAGE.get(), this.models().cross(name(SKUNK_CABBAGE.get()), modTexture("skunk_cabbage")).renderType("cutout"));
        this.itemModels().basicItem(GHOST_PIPE.get().asItem());
        this.pinkPetals(PHLOX);

        //Mushroom Stuff
        this.crossCutout(BLEWIT_MUSHROOM);
        this.mushroomColony(BLEWIT_MUSHROOM_COLONY);
        this.wallMushroom(WALL_RED_MUSHROOM, modTexture("wall_red_mushroom"));
        this.wallMushroom(WALL_BROWN_MUSHROOM, modTexture("wall_brown_mushroom"));
        this.wallMushroom(WALL_BLEWIT_MUSHROOM, modTexture("wall_blewit_mushroom"));
        this.wallMushroomColony(WALL_RED_MUSHROOM_COLONY, "wall_red_mushroom", "wall_red_");
        this.wallMushroomColony(WALL_BROWN_MUSHROOM_COLONY, "wall_brown_mushroom", "wall_brown_");
        this.wallMushroomColony(WALL_BLEWIT_MUSHROOM_COLONY, "wall_blewit_mushroom", "wall_blewit_");
            //Unique Mushroom
        this.tinderConk();

        //Other
        this.sapTrap();
        this.sapSplotch();
        this.suspiciousLitter();

        //Lighting
        this.ghostPipeTorch();

    }
    private void ghostPipeTorch() {
        ModelFile standingModel = this.models()
                .getExistingFile(modLoc("block/ghost_pipe_torch"));

        ModelFile wallModel = this.models()
                .getExistingFile(modLoc("block/ghost_pipe_torch_wall"));

        this.simpleBlock(GHOST_PIPE_TORCH.get(), standingModel);

        this.getVariantBuilder(WALL_GHOST_PIPE_TORCH.get()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(wallModel)
                .rotationY(((int) state.getValue(WallTorchBlock.FACING).toYRot() + 90) % 360)
                .build());

        this.itemModels().basicItem(FIItems.GHOST_PIPE_TORCH.get());
    }
    private void tinderConk() {
        VariantBlockStateBuilder builder = this.getVariantBuilder(TINDER_CONK.get());
        for (int age = 0; age <= TinderConkBlock.MAX_AGE; age++) {
            ModelFile model = new ModelFile.UncheckedModelFile(modLoc("block/tinder_conk_stage_" + age));
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                builder.partialState()
                        .with(TinderConkBlock.AGE, age)
                        .with(TinderConkBlock.FACING, direction)
                        .modelForState()
                        .modelFile(model)
                        .rotationY((int) direction.toYRot())
                        .addModel();
            }
        }
        this.itemModels().getBuilder(name(TINDER_CONK.get())).parent(new ModelFile.UncheckedModelFile(modLoc("block/tinder_conk_stage_4")));

    }

    private void wallMushroom(DeferredHolder<Block, Block> block, ResourceLocation texture) {
        ModelFile model = wallMushroomModel(name(block.get()), texture);

        this.getVariantBuilder(block.get()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(model)
                .rotationY(((int) state.getValue(WallMushroomBlock.FACING).toYRot() + 180) % 360)
                .uvLock(true)
                .build());
    }

    private void wallMushroomColony(DeferredHolder<Block, Block> colony, String modelPrefix, String texturePrefix) {
        Block block = colony.get();
        VariantBlockStateBuilder builder = this.getVariantBuilder(block);

        for (int i = 0; i <= MushroomColonyBlock.COLONY_AGE.getPossibleValues().size() - 1; i++) {
            ModelFile stageModel = wallMushroomModel("%s_stage_%d".formatted(modelPrefix, i), modTexture("%s%d".formatted(texturePrefix, i)));

            for (Direction direction : Direction.Plane.HORIZONTAL) {
                builder.partialState()
                        .with(MushroomColonyBlock.COLONY_AGE, i)
                        .with(WallMushroomColonyBlock.FACING, direction)
                        .modelForState()
                        .modelFile(stageModel)
                        .rotationY(((int) direction.toYRot() + 180) % 360)
                        .uvLock(true)
                        .addModel();
            }
        }
    }

    private ModelFile wallMushroomModel(String modelName, ResourceLocation texture) {
        return this.models().withExistingParent(modelName, modLoc("block/v_cross"))
                .texture("cross", texture)
                .texture("particle", texture)
                .renderType("cutout");
    }
    private void pinkPetals(DeferredHolder<Block, ? extends Block> block) {
        this.getVariantBuilder(block.get()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(new ModelFile.UncheckedModelFile(modLoc("block/phlox_%s".formatted(state.getValue(PinkPetalsBlock.AMOUNT)))))
                .rotationY(((int) state.getValue(PinkPetalsBlock.FACING).toYRot() + 180) % 360)
                .build());

        this.itemModels().basicItem(block.get().asItem());
    }

    private void condensedDirt() {
        this.condensedBlock(CONDENSED_DIRT.get(), mcLoc("block/dirt"));
    }

    private void condensedSand() {
        this.condensedBlock(CONDENSED_SAND.get(), mcLoc("block/sand"));
    }

    private void condensedBlock(Block block, ResourceLocation texture) {
        BlockModelBuilder model = this.models().withExistingParent(name(block), modLoc("block/shallow_block"))
                .texture("all", texture)
                .texture("particle", texture);

        this.simpleBlock(block, model);
        this.blockItem(block);
    }
    public void slabBlock(SlabBlock block, ResourceLocation side, ResourceLocation bottom, ResourceLocation top) {
        ModelFile slab = models().slab(name(block), side, bottom, top);
        ModelFile slabTop = models().slabTop(name(block) + "_top", side, bottom, top);
        ModelFile slabDouble = models().cubeBottomTop(name(block) + "_double", side, bottom, top);

        this.slabBlock(block, slab, slabTop, slabDouble);
        this.blockItem(block);
    }

    private void age5Crop(DeferredHolder<Block, Block> crop, DeferredHolder<Item, Item> seeds) {
        CropBlock cropBlock = (CropBlock) crop.get();
        VariantBlockStateBuilder builder = this.getVariantBuilder(cropBlock);
        IntegerProperty age = (IntegerProperty) cropBlock.getStateDefinition().getProperty("age");

        for (int i = 0; i <= cropBlock.getMaxAge(); i++) {
            builder.partialState().with(age, i)
                    .modelForState()
                    .modelFile(models().cross("%s_stage%d".formatted(name(cropBlock), i),
                            concatRL(blockTexture(cropBlock), "_stage%d".formatted(i))).renderType("cutout"))
                    .addModel();
        }
        this.itemModels().basicItem(seeds.get());
    }
    private void hangingLilacLeavesBlock() {
        Block leaves = HANGING_LILAC_LEAVES.get();
        ResourceLocation[] textures = new ResourceLocation[]{
                modTexture("hanging_lilac_leaves_stage_0"),
                modTexture("hanging_lilac_leaves_stage_1"),
                modTexture("hanging_lilac_leaves_stage2"),
                modTexture("hanging_lilac_leaves_stage3")
        };
        this.getVariantBuilder(leaves).forAllStates(state -> {
            int age = state.getValue(HangingLilacLeavesBlock.AGE);
            ResourceLocation texture = textures[Math.min(age, textures.length - 1)];
            return ConfiguredModel.builder()
                    .modelFile(models().cross("%s_stage%d".formatted(name(leaves), age), texture).renderType("cutout"))
                    .build();
        });
    }

    private void cabinetBlock(DeferredHolder<Block, ? extends Block> cabinet) {
        Block block = cabinet.get();
        ModelFile closedModel = this.models().getBuilder(name(block))
                .parent(new ModelFile.UncheckedModelFile("farmersdelight:block/oak_cabinet"))
                .texture("top", modTexture("lilac_cabinet_top"))
                .texture("bottom", modTexture("lilac_cabinet_top"))
                .texture("side", modTexture("lilac_cabinet_side"))
                .texture("front", modTexture("lilac_cabinet_front"))
                .texture("particle", modTexture("lilac_cabinet_side"));
        ModelFile openModel = this.models().getBuilder(name(block) + "_open")
                .parent(new ModelFile.UncheckedModelFile("farmersdelight:block/oak_cabinet_open"))
                .texture("top", modTexture("lilac_cabinet_top"))
                .texture("bottom", modTexture("lilac_cabinet_top"))
                .texture("side", modTexture("lilac_cabinet_side"))
                .texture("front", modTexture("lilac_cabinet_front"))
                .texture("front_open", modTexture("lilac_cabinet_front_open"))
                .texture("particle", modTexture("lilac_cabinet_side"));

        VariantBlockStateBuilder builder = this.getVariantBuilder(block);
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            int rotationY = ((int) direction.toYRot() + 180) % 360;
            builder.partialState()
                    .with(CabinetBlock.FACING, direction)
                    .with(CabinetBlock.OPEN, false)
                    .modelForState()
                    .modelFile(closedModel)
                    .rotationY(rotationY)
                    .addModel();
            builder.partialState()
                    .with(CabinetBlock.FACING, direction)
                    .with(CabinetBlock.OPEN, true)
                    .modelForState()
                    .modelFile(openModel)
                    .rotationY(rotationY)
                    .addModel();
        }

        this.blockItem(block);
    }


    private void diffuserBlock() {
        Block diffuser = DIFFUSER.get();

        BlockModelBuilder model = this.models().getBuilder(name(diffuser))
                .parent(new ModelFile.UncheckedModelFile(mcLoc("block/block")))
                .texture("1", modTexture("diffuser_bottom"))
                .texture("2", modTexture("diffuser_side"))
                .texture("3", modTexture("diffuser_top"))
                .texture("particle", modTexture("diffuser_side"));

        model.element().from(4f, 0f, 4f).to(12f, 12f, 12f)
                .face(Direction.NORTH).uvs(4f, 4f, 12f, 16f).texture("#2").end()
                .face(Direction.EAST).uvs(4f, 4f, 12f, 16f).texture("#2").end()
                .face(Direction.SOUTH).uvs(4f, 4f, 12f, 16f).texture("#2").end()
                .face(Direction.WEST).uvs(4f, 4f, 12f, 16f).texture("#2").end()
                .face(Direction.UP).uvs(4f, 4f, 12f, 12f).texture("#3").end()
                .face(Direction.DOWN).uvs(4f, 4f, 12f, 12f).texture("#1").end()
                .end();

        model.element().from(9f, 12f, 6f).to(10f, 14f, 10f)
                .face(Direction.NORTH).uvs(9f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.EAST).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.SOUTH).uvs(6f, 2f, 7f, 4f).texture("#2").end()
                .face(Direction.WEST).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.UP).uvs(10f, 3f, 6f, 2f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#2").end()
                .face(Direction.DOWN).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .end();

        model.element().from(6f, 12f, 6f).to(7f, 14f, 10f)
                .face(Direction.NORTH).uvs(9f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.EAST).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.SOUTH).uvs(6f, 2f, 7f, 4f).texture("#2").end()
                .face(Direction.WEST).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .face(Direction.UP).uvs(10f, 3f, 6f, 2f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#2").end()
                .face(Direction.DOWN).uvs(6f, 2f, 10f, 4f).texture("#2").end()
                .end();

        model.element().from(7f, 12f, 6f).to(9f, 14f, 7f)
                .face(Direction.NORTH).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.EAST).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.SOUTH).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.WEST).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.UP).uvs(7f, 2f, 9f, 3f).texture("#2").end()
                .face(Direction.DOWN).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .end();

        model.element().from(7f, 12f, 9f).to(9f, 14f, 10f)
                .face(Direction.NORTH).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.EAST).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.SOUTH).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.WEST).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .face(Direction.UP).uvs(7f, 2f, 9f, 3f).texture("#2").end()
                .face(Direction.DOWN).uvs(7f, 2f, 9f, 4f).texture("#2").end()
                .end();

        this.simpleBlock(diffuser, model);
        this.blockItem(diffuser);
    }
    private void suspiciousLitter() {
        Block forestLitter = SUSPICIOUS_LEAF_LITTER.get();
        ModelFile oak = litterModel("suspicious_leaf_litter_oak",
                mcLoc("block/oak_leaves"));
        ModelFile birch = litterModel("suspicious_leaf_litter_birch",
                mcLoc("block/birch_leaves"));
        ModelFile flower = litterModel("suspicious_leaf_litter_flower",
                modLoc("block/blossoming_lilac_leaves"));
        ModelFile spruce = litterModel("suspicious_leaf_litter_spruce",
                mcLoc("block/spruce_leaves"));
        ModelFile darkOak = litterModel("suspicious_leaf_litter_dark_oak",
                mcLoc("block/dark_oak_leaves"));

        this.getVariantBuilder(forestLitter).forAllStates(state -> {
            SuspiciousLitterBlock.FoliageType foliage = state.getValue(SuspiciousLitterBlock.FOLIAGE);
            ModelFile model = switch (foliage) {
                case BIRCH -> birch;
                case FLOWER -> flower;
                case SPRUCE -> spruce;
                case DARK_OAK -> darkOak;
                default -> oak;
            };
            return ConfiguredModel.builder().modelFile(model).build();
        });

        this.itemModels().withExistingParent(name(forestLitter), modLoc("block/suspicious_leaf_litter_oak"));
    }

    private ModelFile litterModel(String name, ResourceLocation litterTexture) {
        return this.models().withExistingParent(name, modLoc("block/suspicious_leaf_litter"))
                .texture("2", litterTexture)
                .texture("particle", litterTexture);
    }



    public void crossCutout(DeferredHolder<Block, ? extends Block> cross) {
        this.crossCutout(cross, name(cross.get()));
    }

    public void crossCutout(DeferredHolder<Block, ? extends Block> cross, String textureName) {
        this.simpleBlock(cross.get(), this.models().cross(name(cross.get()), modTexture(textureName))
                .renderType("cutout"));
        this.generatedItem(cross.get(), "block");
    }
    public void doubleCrossCutout(DeferredHolder<Block, ? extends Block> plant) {
        DoublePlantBlock block = (DoublePlantBlock) plant.get();
        ModelFile lower = this.models().cross(name(block) + "_lower", concatRL(this.blockTexture(block), "_lower"))
                .renderType("cutout");
        ModelFile upper = this.models().cross(name(block) + "_upper", concatRL(this.blockTexture(block), "_upper"))
                .renderType("cutout");

        this.getVariantBuilder(block)
                .partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)
                .modelForState().modelFile(lower).addModel();

        this.getVariantBuilder(block)
                .partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER)
                .modelForState().modelFile(upper).addModel();

        this.itemModels().withExistingParent(name(block), mcLoc("item/generated"))
                .texture("layer0", concatRL(this.blockTexture(block), "_lower"));
    }

    public void sackBlock(DeferredHolder<Block, ? extends Block> block) {
        String name = name(block.get());
        this.simpleBlock(block.get(), models().cube(name,
                modTexture(name + "_bottom"), modTexture(name + "_top"),  modTexture(name + "_side"),
                modTexture(name + "_side_special"), modTexture(name + "_side"),
                modTexture(name + "_side")).texture("particle", modTexture(name + "_top")));

        this.blockItem(block.get());
    }

    public void crateBlock(DeferredHolder<Block, ? extends Block> block) {
        String cropName = name(block.get());
        this.simpleBlock(block.get(),
                models().cubeBottomTop(cropName, modTexture(cropName + "_side"),
                        modTexture("crate_bottom"),
                        modTexture(cropName + "_top")));


        this.blockItem(block.get());
    }

    private void bountifulLeaves(DeferredHolder<Block, ? extends Block> block, Block base) {
        Block leaves = block.get();

        if (leaves instanceof BountifulLeavesBlock bountifulLeaves) {
            this.getVariantBuilder(bountifulLeaves).forAllStatesExcept(state -> {
                int age = bountifulLeaves.getAge(state);
                String stageName = "%s_stage%d".formatted(name(bountifulLeaves), age);

                ModelFile stageModel = models()
                        .withExistingParent(stageName, "foragersinsight:block/leaves_with_overlay")
                        .texture("all", blockTexture(base))
                        .texture("overlay", concatRL(blockTexture(bountifulLeaves), "_stage%d".formatted(age)));

                return ConfiguredModel.builder().modelFile(stageModel).build();
            }, LeavesBlock.DISTANCE, LeavesBlock.PERSISTENT, LeavesBlock.WATERLOGGED);

            this.itemModels().withExistingParent(name(bountifulLeaves), concatRL(blockTexture(bountifulLeaves), "_stage0"));
            return;
        }

        if (leaves instanceof LeavesBlock leavesBlock) {
            this.simpleBlock(leavesBlock, models().cubeAll(name(leavesBlock), blockTexture(leavesBlock)).renderType("cutout_mipped"));
            this.blockItem(leavesBlock);
        }

    }

    public void RoseCrop(DeferredHolder<Block, ? extends Block> crop) {
        RoseCropBlock block = (RoseCropBlock) crop.get();

        this.getVariantBuilder(block).forAllStates(state -> {
            int age;
            String half;
            if (RoseCropBlock.isIllegalState(state)) {
                age = 0;
                half = "lower";
            }
            else {
                age = state.getValue(RoseCropBlock.AGE);
                half = state.getValue(RoseCropBlock.HALF) == DoubleBlockHalf.UPPER ? "upper" : "lower";
            }
            return ConfiguredModel.builder().modelFile(models().withExistingParent("rose_hip_stage%d_%s".formatted(age, half), "block/cross")
                    .texture("cross", concatRL(modTexture("rose_hip"), "_stage%d_%s".formatted(age, half))).renderType("cutout")).build();
        });

        this.itemModels().basicItem(crop.get().asItem());
    }
    public void RoselleCrop(DeferredHolder<Block, ? extends Block> crop) {
        RoseCropBlock block = (RoseCropBlock) crop.get();

        this.getVariantBuilder(block).forAllStates(state -> {
            int age;
            String half;
            if (RoseCropBlock.isIllegalState(state)) {
                age = 0;
                half = "lower";
            }
            else {
                age = state.getValue(RoseCropBlock.AGE);
                half = state.getValue(RoseCropBlock.HALF) == DoubleBlockHalf.UPPER ? "upper" : "lower";
            }
            return ConfiguredModel.builder().modelFile(models().withExistingParent("roselle_crop_stage%d_%s".formatted(age, half), "block/cross")
                    .texture("cross", concatRL(modTexture("roselle_crop"), "_stage%d_%s".formatted(age, half))).renderType("cutout")).build();
        });

        this.itemModels().basicItem(crop.get().asItem());
    }
    private void sapSplotch() {
        Block sapSplotch = SAP_SPLOTCH.get();
        BlockModelBuilder model = this.models().getBuilder(name(sapSplotch))
                .ao(false)
                .texture("0", modTexture("sap_splotch"))
                .texture("particle", modTexture("sap_splotch"))
                .renderType("cutout");

        model.element().from(0f, 0.05f, 0f).to(16f, 0.05f, 16f)
                .face(Direction.NORTH).uvs(0f, 2f, 16f, 2f).texture("#0").end()
                .face(Direction.EAST).uvs(0f, 2f, 16f, 2f).texture("#0").end()
                .face(Direction.SOUTH).uvs(0f, 2f, 16f, 2f).texture("#0").end()
                .face(Direction.WEST).uvs(0f, 2f, 16f, 2f).texture("#0").end()
                .face(Direction.UP).uvs(0f, 0f, 16f, 16f).texture("#0").end()
                .face(Direction.DOWN).uvs(0f, 16f, 16f, 0f).texture("#0").end()
                .end();

        model.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(75f, 45f, 0f).translation(0f, 2.5f, 0f).scale(0.375f).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(75f, 45f, 0f).translation(0f, 2.5f, 0f).scale(0.375f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0f, 45f, 0f).scale(0.4f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0f, -135f, 0f).scale(0.4f).end()
                .transform(ItemDisplayContext.GROUND).translation(0f, 3f, 0f).scale(0.25f).end()
                .transform(ItemDisplayContext.GUI).rotation(30f, -135f, 0f).scale(0.625f).end()
                .transform(ItemDisplayContext.FIXED).scale(0.5f).end();

        this.simpleBlock(sapSplotch, model);
        this.blockItem(sapSplotch);
    }


    private void sapTrap() {
        Block sapTrap = SAP_TRAP.get();
        BlockModelBuilder model = this.models().getBuilder(name(sapTrap))
                .ao(false)
                .texture("particle", modTexture("sap_trap_top"))
                .texture("3", modTexture("sap_trap_side"))
                .texture("4", modTexture("sap_trap_bottom"))
                .texture("5", modTexture("sap_trap_top"));

        model.element().from(0f, 0f, 0f).to(16f, 2f, 16f)
                .face(Direction.NORTH).uvs(0f, 0f, 16f, 2f).texture("#3").end()
                .face(Direction.EAST).uvs(0f, 0f, 16f, 2f).texture("#3").end()
                .face(Direction.SOUTH).uvs(0f, 0f, 16f, 2f).texture("#3").end()
                .face(Direction.WEST).uvs(0f, 0f, 16f, 2f).texture("#3").end()
                .face(Direction.UP).uvs(0f, 0f, 16f, 16f).texture("#5").end()
                .face(Direction.DOWN).uvs(0f, 0f, 16f, 16f).texture("#4").end()
                .end();

        model.transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(75f, 45f, 0f).translation(0f, 2.5f, 1f).scale(0.375f).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(75f, 45f, 0f).translation(0f, 2.5f, 1f).scale(0.375f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0f, 45f, 0f).translation(0f, 1.75f, 0f).scale(0.4f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0f, -135f, 0f).translation(0f, 1.75f, 0f).scale(0.4f).end()
                .transform(ItemDisplayContext.GROUND).translation(0f, 3f, 0f).scale(0.25f).end()
                .transform(ItemDisplayContext.GUI).rotation(30f, -135f, 0f).scale(0.625f).end()
                .transform(ItemDisplayContext.HEAD).translation(0f, 12.25f, 0f).scale(0.75f).end()
                .transform(ItemDisplayContext.FIXED).scale(0.5f).end();

        this.getVariantBuilder(sapTrap)
                .partialState().with(SapTrapBlock.TRIGGERED, false).modelForState().modelFile(model).addModel()
                .partialState().with(SapTrapBlock.TRIGGERED, true).modelForState().modelFile(model).addModel();
        this.blockItem(sapTrap);
    }


    public void matBlock(DeferredHolder<Block, ? extends Block> block, String texture) {
        this.simpleBlock(block.get(),
                models().withExistingParent(name(block.get()), mcLoc("block/carpet"))
                        .texture("wool", modTexture(texture))
                        .renderType("cutout"));
        this.blockItem(block.get());
    }

        private void spruceTipBlock() {
        Block tip = ((DeferredHolder<Block, ? extends Block>) com.tiomadre.foragersinsight.core.registry.FIBlocks.BOUNTIFUL_SPRUCE_TIPS).get();
        this.getVariantBuilder(tip).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(models().cross("%s_stage%d".formatted(name(tip), state.getValue(SpruceTipBlock.AGE)),
                                concatRL(blockTexture(tip), "_stage%d".formatted(state.getValue(SpruceTipBlock.AGE))))
                        .renderType("cutout")).build());
    }


    private void tapperBlock() {
        Block tapper = TAPPER.get();

        ModelFile[] sapFillModels = new ModelFile[] {
                tapperModel(name(tapper), "bucket_top_stage0", "bucket_bottom", "bucket_side", "knife_tap"),
                tapperModel(name(tapper) + "_stage1", "bucket_top_stage1", "bucket_bottom", "bucket_side", "sappy_knife_tap"),
                tapperModel(name(tapper) + "_stage2", "bucket_top_stage2", "bucket_bottom", "bucket_side", "sappy_knife_tap"),
                tapperModel(name(tapper) + "_stage3", "bucket_top_stage3", "bucket_bottom", "bucket_side", "sappy_knife_tap"),
                tapperModel(name(tapper) + "_stage4", "bucket_top_stage4", "bucket_bottom", "bucket_side_full", "sappy_knife_tap")
        };

        ModelFile[] syrupFillModels = new ModelFile[] {
                tapperModel(name(tapper) + "_syrup", "syrup_bucket_top", "syrup_bucket_bottom", "syrup_bucket_side", "knife_tap"),
                tapperModel(name(tapper) + "_syrup_stage1", "syrup_bucket_top_stage1", "syrup_bucket_bottom", "syrup_bucket_side", "syrup_knife_tap"),
                tapperModel(name(tapper) + "_syrup_stage2", "syrup_bucket_top_stage2", "syrup_bucket_bottom", "syrup_bucket_side", "syrup_knife_tap"),
                tapperModel(name(tapper) + "_syrup_stage3", "syrup_bucket_top_stage3", "syrup_bucket_bottom", "syrup_bucket_side", "syrup_knife_tap"),
                tapperModel(name(tapper) + "_syrup_stage4", "syrup_bucket_top_stage4", "syrup_bucket_bottom", "syrup_bucket_side_full", "syrup_knife_tap")
        };

        VariantBlockStateBuilder builder = this.getVariantBuilder(tapper);
        for (int fill = 0; fill < sapFillModels.length; fill++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                int rotationY = switch (direction) {
                    case EAST -> 90;
                    case SOUTH -> 180;
                    case WEST -> 270;
                    default -> 0;
                };
                ModelFile sapModel = sapFillModels[fill];
                builder.partialState()
                        .with(TapperBlock.FILL, fill)
                        .with(TapperBlock.FACING, direction)
                        .with(TapperBlock.ENCHANTED, false)
                        .modelForState()
                        .modelFile(sapModel)
                        .rotationY((int) direction.toYRot())
                        .addModel();

                ModelFile syrupModel = syrupFillModels[fill];
                builder.partialState()
                        .with(TapperBlock.FILL, fill)
                        .with(TapperBlock.FACING, direction)
                        .with(TapperBlock.ENCHANTED, true)
                        .modelForState()
                        .modelFile(syrupModel)
                        .rotationY((int) direction.toYRot())
                        .addModel();
            }
        }
    }
    private void thinLogBlock(DeferredHolder<Block, ? extends Block> log, ResourceLocation side, ResourceLocation end) {
        RotatedPillarBlock block = (RotatedPillarBlock) log.get();
        ModelFile vertical = models().withExistingParent(name(block), modLoc("block/thin_log"))
                .texture("side", side)
                .texture("end", end)
                .texture("particle", side);
        ModelFile horizontal = models().withExistingParent("%s_horizontal".formatted(name(block)), modLoc("block/thin_log_horizontal"))
                .texture("side", side)
                .texture("end", end)
                .texture("particle", side);

        this.getVariantBuilder(block)
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.X)
                .modelForState().modelFile(horizontal).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Y)
                .modelForState().modelFile(vertical).addModel()
                .partialState().with(RotatedPillarBlock.AXIS, Direction.Axis.Z)
                .modelForState().modelFile(horizontal).rotationY(90).addModel();

        this.blockItem(block);
    }

    private void hollowLogBlock() {
        RotatedPillarBlock block = (RotatedPillarBlock) HOLLOW_LOG.get();

        VariantBlockStateBuilder builder = this.getVariantBuilder(block);
        for (Direction.Axis axis : Direction.Axis.values()) {
            int rotationX = axis == Direction.Axis.Y ? 0 : 90;
            int rotationY = axis == Direction.Axis.X ? 90 : 0;

            for (HollowLogBlock.LogTexture texture : HollowLogBlock.LogTexture.values()) {
                ModelFile textureModel = models().withExistingParent("hollow_log_" + texture.getSerializedName(), modLoc("block/hollow_log"))
                        .texture("1", hollowLogSide(texture))
                        .texture("2", hollowLogTop(texture))
                        .texture("5", hollowLogStrippedSide(texture))
                        .texture("particle", hollowLogSide(texture));

                ConfiguredModel.Builder<?> configuredModel = ConfiguredModel.builder()
                        .modelFile(textureModel)
                        .rotationX(rotationX);

                if (rotationY != 0) {
                    configuredModel.rotationY(rotationY);
                }

                builder.partialState()
                        .with(RotatedPillarBlock.AXIS, axis)
                        .with(HollowLogBlock.LOG_TEXTURE, texture)
                        .setModels(configuredModel.build());
            }
        }

        this.itemModels().withExistingParent(name(block), modLoc("block/hollow_log_oak"));
    }

    private ResourceLocation hollowLogSide(HollowLogBlock.LogTexture texture) {
        return mcLoc("block/" + texture.getSerializedName() + "_log");
    }

    private ResourceLocation hollowLogTop(HollowLogBlock.LogTexture texture) {
        return mcLoc("block/" + texture.getSerializedName() + "_log_top");
    }

    private ResourceLocation hollowLogStrippedSide(HollowLogBlock.LogTexture texture) {
        return mcLoc("block/stripped_" + texture.getSerializedName() + "_log");
    }

    private void sliceableCake() {
        SliceableCakeBlock cake = (SliceableCakeBlock) ACORN_CARROT_CAKE.get();
        String name = name(cake);

        VariantBlockStateBuilder builder = this.getVariantBuilder(cake);
        for (int bites = 0; bites < cake.getMaxBites(); bites++) {
            String parent = bites == 0 ? "block/cake" : "block/cake_slice" + bites;
            ModelFile model = this.models().withExistingParent(bites == 0 ? name : name + "_slice" + bites, mcLoc(parent))
                    .texture("particle", modTexture(name + "_side"))
                    .texture("bottom", modTexture(name + "_bottom"))
                    .texture("top", modTexture(name + "_top"))
                    .texture("side", modTexture(name + "_side"))
                    .texture("inner", modTexture(name + "_inner"));

            builder.partialState().with(SliceableCakeBlock.BITES, bites)
                    .modelForState().modelFile(model)
                    .addModel();
        }
    }
    private void rainbowSandwichFeast() {
        Block feast = RAINBOW_SANDWICH.get();
        VariantBlockStateBuilder builder = this.getVariantBuilder(feast);
        for (int bites = 0; bites < 4; bites++) {
            String modelName = "rainbow_sandwich_stage" + bites;
            ModelFile model = new ModelFile.UncheckedModelFile(modLoc("block/" + modelName));
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                builder.partialState()
                        .with(RainbowSandwichFeastBlock.BITES, bites)
                        .with(RainbowSandwichFeastBlock.FACING, direction)
                        .modelForState()
                        .modelFile(model)
                        .rotationY(((int) direction.toYRot() + 180) % 360)
                        .addModel();
            }
        }

        this.itemModels().withExistingParent("rainbow_sandwich", mcLoc("item/generated"))
                .texture("layer0", modLoc("item/rainbow_sandwich"));
    }
        private void mushroomColony(DeferredHolder<Block, Block> colony) {
        Block block = colony.get();
        VariantBlockStateBuilder builder = this.getVariantBuilder(block);
        IntegerProperty age = MushroomColonyBlock.COLONY_AGE;
        String name = name(block);

        for (int i = 0; i <= MushroomColonyBlock.COLONY_AGE.getPossibleValues().size() - 1; i++) {
            ModelFile stageModel = this.models().withExistingParent("%s_stage%d".formatted(name, i), mcLoc("block/cross"))
                    .texture("cross", modTexture("%s_stage%d".formatted(name, i)))
                    .renderType("cutout");
            builder.partialState().with(age, i).modelForState().modelFile(stageModel).addModel();
        }

        this.itemModels().withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", itemTexture(block));
    }


    private ModelFile tapperModel(String name, String bucketTop, String bucketBottom, String bucketSide, String tapTexture) {
        BlockModelBuilder builder = this.models().getBuilder(name)
                .texture("particle", modTexture(bucketTop))
                .texture("4", modTexture(bucketTop))
                .texture("7", modTexture(bucketBottom))
                .texture("8", modTexture(bucketSide))
                .texture("12", modTexture(tapTexture));

        builder.element().from(7.5f, 12f, 0f).to(8.5f, 15f, 6f)
                .face(Direction.NORTH).uvs(8f, 5f, 9f, 8f).texture("#12").end()
                .face(Direction.EAST).uvs(0f, 1f, 6f, 4f).texture("#12").end()
                .face(Direction.SOUTH).uvs(5f, 5f, 4f, 8f).texture("#12").end()
                .face(Direction.WEST).uvs(0f, 1f, 6f, 4f).texture("#12").end()
                .face(Direction.UP).uvs(6f, 1f, 0f, 2f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#12").end()
                .face(Direction.DOWN).uvs(6f, 3f, 0f, 4f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#12").end()
                .end();

        builder.element().from(7.5f, 13f, 6f).to(8.5f, 15f, 11f)
                .face(Direction.NORTH).uvs(10f, 1f, 9f, 3f).texture("#12").end()
                .face(Direction.EAST).uvs(10f, 3f, 5f, 1f).texture("#12").end()
                .face(Direction.SOUTH).uvs(9f, 1f, 10f, 3f).texture("#12").end()
                .face(Direction.WEST).uvs(5f, 3f, 10f, 1f).texture("#12").end()
                .face(Direction.UP).uvs(10f, 1f, 5f, 2f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#12").end()
                .face(Direction.DOWN).uvs(10f, 1f, 5f, 2f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#12").end()
                .end();

        builder.element().from(3.5f, 2f, 1f).to(12.5f, 11f, 10f)
                .face(Direction.NORTH).uvs(0f, 2f, 9f, 11f).texture("#8").end()
                .face(Direction.EAST).uvs(0f, 2f, 9f, 11f).texture("#8").end()
                .face(Direction.SOUTH).uvs(0f, 2f, 9f, 11f).texture("#8").end()
                .face(Direction.WEST).uvs(0f, 2f, 9f, 11f).texture("#8").end()
                .face(Direction.UP).uvs(0f, 0f, 9f, 9f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#4").end()
                .face(Direction.DOWN).uvs(0f, 0f, 9f, 9f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#7").end()
                .end();

        builder.element().from(11.5f, 11f, 5f).to(11.5f, 15f, 6f)
                .face(Direction.NORTH).uvs(10f, 6f, 11f, 1f).texture("#8").end()
                .face(Direction.EAST).uvs(10f, 5f, 11f, 1f).texture("#8").end()
                .face(Direction.SOUTH).uvs(10f, 6f, 11f, 1f).texture("#8").end()
                .face(Direction.WEST).uvs(10f, 5f, 11f, 1f).texture("#8").end()
                .face(Direction.UP).uvs(10f, 6f, 11f, 1f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#8").end()
                .face(Direction.DOWN).uvs(10f, 5f, 11f, 1f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#8").end()
                .end();

        builder.element().from(4.5f, 11f, 5f).to(4.5f, 15f, 6f)
                .face(Direction.NORTH).uvs(10f, 6f, 11f, 1f).texture("#8").end()
                .face(Direction.EAST).uvs(10f, 5f, 11f, 1f).texture("#8").end()
                .face(Direction.SOUTH).uvs(10f, 6f, 11f, 1f).texture("#8").end()
                .face(Direction.WEST).uvs(10f, 5f, 11f, 1f).texture("#8").end()
                .face(Direction.UP).uvs(10f, 6f, 11f, 1f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#8").end()
                .face(Direction.DOWN).uvs(10f, 5f, 11f, 1f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#8").end()
                .end();

        builder.element().from(4.5f, 15f, 5f).to(11.5f, 15f, 6f)
                .face(Direction.NORTH).uvs(10f, 1f, 11f, 10f).texture("#8").end()
                .face(Direction.EAST).uvs(10f, 1f, 11f, 10f).texture("#8").end()
                .face(Direction.SOUTH).uvs(10f, 1f, 11f, 10f).texture("#8").end()
                .face(Direction.WEST).uvs(10f, 1f, 11f, 10f).texture("#8").end()
                .face(Direction.UP).uvs(10f, 0f, 11f, 7f).rotation(ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90).texture("#8").end()
                .face(Direction.DOWN).uvs(10f, 0f, 11f, 7f).rotation(ModelBuilder.FaceRotation.CLOCKWISE_90).texture("#8").end()
                .end();

        return builder;
    }
    private void sealedPlanksBlock(DeferredHolder<Block, Block> block, ResourceLocation texture) {
        this.simpleBlock(block.get(), this.models().cubeAll(name(block.get()), texture));
        this.blockItem(block.get());
    }

}