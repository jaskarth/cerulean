package fmt.cerulean.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;

public class StarbloomBlock extends CeruleanPlantBlock {
    public static final IntProperty PETALS = IntProperty.of("petals", 0, 5);

    public StarbloomBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.getDefaultState()
                .with(PETALS, 5));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(PETALS);
    }
}
