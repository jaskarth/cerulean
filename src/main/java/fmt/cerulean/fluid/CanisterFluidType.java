package fmt.cerulean.fluid;

import com.mojang.serialization.Codec;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.registry.CeruleanItems;
import io.netty.buffer.ByteBuf;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public enum CanisterFluidType {
	EMPTY(List.of(), null),
	POLYETHYLENE(List.of(CeruleanFluids.POLYETHYLENE, CeruleanFluids.REALIZED_POLYETHYLENE), CeruleanFluids.REALIZED_POLYETHYLENE.getDefaultState()),
	WATER(List.of(Fluids.WATER), Fluids.WATER.getDefaultState()),
	LAVA(List.of(Fluids.LAVA), Fluids.LAVA.getDefaultState());

	public static final Codec<CanisterFluidType> CODEC = Codec.INT.xmap(i -> CanisterFluidType.values()[i], CanisterFluidType::ordinal);
	public static final PacketCodec<ByteBuf, CanisterFluidType> PACKET_CODEC = PacketCodecs.INTEGER.xmap(i -> CanisterFluidType.values()[i], CanisterFluidType::ordinal);
    private final List<Fluid> states;
    private final FluidState fluid;

    private static final Map<Fluid, CanisterFluidType> TYPES = new HashMap<>();

    static {
        for (CanisterFluidType value : values()) {
            for (Fluid state : value.states) {
                if (TYPES.get(state) != null) {
                    throw new IllegalStateException("Something's not right...");
                }

                TYPES.put(state, value);
            }
        }
    }

    CanisterFluidType(List<Fluid> states, FluidState fluid) {
        this.states = states;
        this.fluid = fluid;
    }

    public boolean isCompatible(Fluid fluid) {
        return this == EMPTY || this.states.contains(fluid);
    }

    public @Nullable FluidState placementFluidType() {
        return fluid;
    }

    public static @Nullable CanisterFluidType getFluidType(Fluid fluid) {
        return TYPES.getOrDefault(fluid, null);
    }
}
