package fmt.cerulean.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;

public class BlueshadeBlock extends CeruleanPlantBlock {
    public static final IntProperty SATURATION = IntProperty.of("saturation", 0, 5);

    public BlueshadeBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.getDefaultState()
                .with(SATURATION, 5));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(SATURATION);
    }
}
