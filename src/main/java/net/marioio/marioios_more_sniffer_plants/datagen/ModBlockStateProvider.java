package net.marioio.marioios_more_sniffer_plants.datagen;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.marioio.marioios_more_sniffer_plants.block.custom.ExampleCropBlock;
import net.marioio.marioios_more_sniffer_plants.block.custom.GoldenGrassCrop;
import net.marioio.marioios_more_sniffer_plants.block.custom.Rafflesia;
import net.marioio.marioios_more_sniffer_plants.block.custom.RafflesiaCrop;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MarioiosMoreSnifferPlants.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        makeExampleCrop((CropBlock) ModBlocks.EXAMPLE_CROP.get(), "example_stage", "example_stage");

        simpleBlockWithItem(ModBlocks.LIT_TORCHFLOWER_BLOCK.get(), models().cross(blockTexture(ModBlocks.LIT_TORCHFLOWER_BLOCK.get()).getPath(),
                blockTexture(ModBlocks.LIT_TORCHFLOWER_BLOCK.get())).renderType("cutout"));
        litTorchflowerWallBlock(ModBlocks.LIT_TORCHFLOWER_BLOCK_WALL.get());
        simpleBlockWithItem(ModBlocks.POTTED_LIT_TORCHFLOWER.get(), models().singleTexture("potted_lit_torchflower", new ResourceLocation("flower_pot_cross"), "plant",
                blockTexture(ModBlocks.LIT_TORCHFLOWER_BLOCK.get())).renderType("cutout"));
        rafflesia(ModBlocks.RAFFLESIA, "rafflesia");
        pitcherPlant(ModBlocks.HUNGRY_PITCHER_PLANT.get());
        makeRafflesiaCrop(ModBlocks.RAFFLESIA_CROP.get(), "rafflesia_crop_stage");
        makeGoldenGrassCrop((CropBlock) ModBlocks.GOLDEN_GRASS_CROP.get(), "golden_grass_crop_stage", "golden_grass_crop_stage");
        simpleBlockWithItem(ModBlocks.GOLDEN_GRASS.get(), models().cross(blockTexture(ModBlocks.GOLDEN_GRASS.get()).getPath(),
                modLoc("block/golden_grass_crop_stage3")).renderType("cutout"));
        grassBlock(ModBlocks.GOLDEN_GRASS_BLOCK.get(), "golden_grass_block");
        simpleBlockWithItem(ModBlocks.SEAHORSE_BUSH.get(), models().cross(blockTexture(ModBlocks.SEAHORSE_BUSH.get()).getPath(),
                blockTexture(ModBlocks.SEAHORSE_BUSH.get())).renderType("cutout"));
    }

    public void makeExampleCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> exampleCropStates(state, block, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }
    private ConfiguredModel[] exampleCropStates(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().crop(modelName + state.getValue(((ExampleCropBlock) block).getAgeProperty()),
                new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/" + textureName + state.getValue(((ExampleCropBlock) block).getAgeProperty()))).renderType("cutout"));

        return models;
    }

    // Crea un bloque y su item
    private void blockWithItem(RegistryObject<Block> blockRegistryObject){
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void planeBlock(RegistryObject<Block> block, String texture){
        ModelFile model = models().withExistingParent(name(block.get()), new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/plane"))
                .texture("texture", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture))
                .texture("particle", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture)).renderType("cutout");
        simpleBlock(block.get(), model);
    }
    private void rafflesia(RegistryObject<Block> block, String texture){
        ModelFile model = models().withExistingParent(name(block.get()), new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/rafflesia_block"))
                .texture("top", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture + "_top"))
                .texture("bottom", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture))
                .texture("particle", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture)).renderType("cutout");
        this.getVariantBuilder(block.get()).forAllStates((state) -> {
            Direction facing = state.getValue(Rafflesia.FACING);
            int yRot = ((int) facing.toYRot()+180)%360;
            return ConfiguredModel.builder().modelFile(model)
                    .rotationY(yRot).build();
        });
    }

    private void litTorchflowerWallBlock(Block block){
        ModelFile model = models().withExistingParent("lit_torch_flower", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "wall_flower_parent"))
                .texture("0", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/lit_torchflower_block_wall")).renderType("cutout");
        this.getVariantBuilder(block).forAllStates((state) -> {
            Direction facing = state.getValue(WallTorchBlock.FACING);
            int yRot = ((int) facing.toYRot()+180)%360;
            return ConfiguredModel.builder().modelFile(model)
                    .rotationY(yRot).build();
        });
    }

    private void pitcherPlant(Block block){
        getVariantBuilder(block)
            .forAllStates(state -> {
                DoubleBlockHalf half = state.getValue(DoublePlantBlock.HALF);

                String suffix = half == DoubleBlockHalf.UPPER ? "_top" : "_bottom";

                return ConfiguredModel.builder()
                        .modelFile(models().withExistingParent(name(block)+suffix, mcLoc("block/pitcher_plant"+suffix))
                                .texture("top", new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+name(block)+suffix))
                                .renderType("cutout"))
                        .build();
            });
        simpleBlockItem(block, models().withExistingParent(name(block)+"_item",
                        mcLoc("item/generated"))
                .texture("layer0", modLoc("block/" + name(block)+"_top"))
        );
    }

    public void makeRafflesiaCrop(Block block, String textureName) {
        MultiPartBlockStateBuilder builder = getMultipartBuilder(block);
        for (int age = 0; age <= RafflesiaCrop.getMaxAge(); age++) {
            ModelFile model = models()
                    .withExistingParent("rafflesia_crop_stage" + age, modLoc("block/vine_with_overlay"))
                    .texture("overlay", modLoc("block/" + textureName + age))
                    .renderType("cutout");

            builder.part().modelFile(model).rotationY(0).uvLock(true)
                    .addModel().condition(VineBlock.NORTH, true)
                    .condition(RafflesiaCrop.AGE, age)
                    .end();

            builder.part().modelFile(model).rotationY(180).uvLock(true)
                    .addModel().condition(VineBlock.SOUTH, true)
                    .condition(RafflesiaCrop.AGE, age)
                    .end();

            builder.part().modelFile(model).rotationY(90).uvLock(true)
                    .addModel().condition(VineBlock.EAST, true)
                    .condition(RafflesiaCrop.AGE, age)
                    .end();

            builder.part().modelFile(model).rotationY(270).uvLock(true)
                    .addModel().condition(VineBlock.WEST, true)
                    .condition(RafflesiaCrop.AGE, age)
                    .end();

            builder.part().modelFile(model).rotationX(270).uvLock(true)
                    .addModel().condition(VineBlock.UP, true)
                    .condition(RafflesiaCrop.AGE, age)
                    .end();
        }
    }
    public void makeGoldenGrassCrop(CropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> goldenGrassCropStates(state, block, modelName, textureName);

        getVariantBuilder(block).forAllStates(function);
    }
    private ConfiguredModel[] goldenGrassCropStates(BlockState state, CropBlock block, String modelName, String textureName) {
        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models().cross(modelName + state.getValue(((GoldenGrassCrop) block).getAgeProperty()),
                new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/" + textureName + state.getValue(((GoldenGrassCrop) block).getAgeProperty()))).renderType("cutout"));

        return models;
    }
    public void grassBlock(Block block, String texture) {
        BlockModelBuilder model = models().cubeBottomTop(name(block),
                new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture + "_side"),
                mcLoc("block/dirt"),
                new ResourceLocation(MarioiosMoreSnifferPlants.MOD_ID, "block/"+texture + "_top"));

        getVariantBuilder(block).forAllStates(state ->
                ConfiguredModel.builder().modelFile(model)
                        .rotationY((int)(Math.random() * 4) * 90).build()
        );
        simpleBlockItem(ModBlocks.GOLDEN_GRASS_BLOCK.get(), model);
    }

    private String name(Block block) {
        return ForgeRegistries.BLOCKS.getKey(block).getPath();
    }

}
