package me.alphamode.mekanismworldgen.data.state;

import java.util.function.BiFunction;
import java.util.function.Function;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import io.github.fabricators_of_create.porting_lib.models.generators.BlockStateProvider;
import io.github.fabricators_of_create.porting_lib.models.generators.ConfiguredModel;
import io.github.fabricators_of_create.porting_lib.models.generators.ModelFile;
import io.github.fabricators_of_create.porting_lib.models.generators.VariantBlockStateBuilder;
import me.alphamode.mekanismworldgen.data.model.BaseBlockModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.NotNull;

public abstract class BaseBlockStateProvider<PROVIDER extends BaseBlockModelProvider> extends BlockStateProvider {

    private final String modid;
    private final PROVIDER modelProvider;

    public BaseBlockStateProvider(FabricDataOutput output, String modid, ExistingFileHelper existingFileHelper,
                                  BiFunction<FabricDataOutput, ExistingFileHelper, PROVIDER> providerCreator) {
        super(output, modid, existingFileHelper);
        this.modid = modid;
        modelProvider = providerCreator.apply(output, existingFileHelper);
    }

    @NotNull
    @Override
    public String getName() {
        return "Block state provider: " + modid;
    }

    @Override
    public PROVIDER models() {
        return modelProvider;
    }

    protected String getPath(Block holder) {
        return BuiltInRegistries.BLOCK.getKey(holder).getPath();
    }

    protected VariantBlockStateBuilder getVariantBuilder(Holder<Block> blockProvider) {
        return getVariantBuilder(blockProvider.value());
    }

    /**
     * Like directionalBlock but allows us to skip specific properties
     */
    protected void directionalBlock(Holder<Block> block, Function<BlockState, ModelFile> modelFunc, int angleOffset, Property<?>... toSkip) {
        getVariantBuilder(block).forAllStatesExcept(state -> {
            Direction dir = state.getValue(BlockStateProperties.FACING);
            return ConfiguredModel.builder()
                    .modelFile(modelFunc.apply(state))
                    .rotationX(dir == Direction.DOWN ? 180 : dir.getAxis().isHorizontal() ? 90 : 0)
                    .rotationY(dir.getAxis().isVertical() ? 0 : (((int) dir.toYRot()) + angleOffset) % 360)
                    .build();
        }, toSkip);
    }

    protected void simpleBlockItem(Holder<Block> block, ModelFile model) {
        super.simpleBlockItem(block.value(), model);
    }
}