package fmt.cerulean.block.entity;

import java.util.Map;

import com.google.common.collect.Maps;

import fmt.cerulean.block.PipeBlock;
import fmt.cerulean.block.entity.base.SyncedBlockEntity;
import fmt.cerulean.client.particle.StarParticleType;
import fmt.cerulean.flow.FlowOutreach;
import fmt.cerulean.flow.FlowState;
import fmt.cerulean.flow.FlowResource.Brightness;
import fmt.cerulean.flow.recipe.BrushRecipe;
import fmt.cerulean.flow.recipe.BrushRecipes;
import fmt.cerulean.flow.recipe.PigmentInventory;
import fmt.cerulean.registry.CeruleanBlockEntities;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.util.Util;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.AxisDirection;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class PipeBlockEntity extends SyncedBlockEntity implements FlowOutreach {
	private static final Object2IntMap<Block> SIP_RATES = new Object2IntOpenHashMap<>();
	static {
		SIP_RATES.put(CeruleanBlocks.PIPE, 100);
		SIP_RATES.put(CeruleanBlocks.WAXED_PIPE, 100);
		SIP_RATES.put(CeruleanBlocks.EXPOSED_PIPE, 80);
		SIP_RATES.put(CeruleanBlocks.WAXED_EXPOSED_PIPE, 80);
		SIP_RATES.put(CeruleanBlocks.WEATHERED_PIPE, 60);
		SIP_RATES.put(CeruleanBlocks.WAXED_WEATHERED_PIPE, 60);
		SIP_RATES.put(CeruleanBlocks.OXIDIZED_PIPE, 40);
		SIP_RATES.put(CeruleanBlocks.WAXED_OXIDIZED_PIPE, 40);

		SIP_RATES.put(CeruleanBlocks.IRON_VALVE, 100);
		SIP_RATES.put(CeruleanBlocks.FUCHSIA_PIPE, 400);
		SIP_RATES.put(CeruleanBlocks.DUCTILE_BLOCK, 400);
		SIP_RATES.put(CeruleanBlocks.LUSTROUS_PIPE, 400);
		SIP_RATES.put(CeruleanBlocks.CHIMERIC_PIPE, 400);
		SIP_RATES.put(CeruleanBlocks.CHIMERIC_VALVE, 400);
	}
	private FlowState current = FlowState.NONE, next = null;
	private long lastUpdate = Long.MIN_VALUE;
	private int threshold = 0;
	private Direction inputDir;
	private Map<Direction, SpewStatus> spews = Maps.newHashMap();
	private int sipRate;

	public PipeBlockEntity(BlockPos pos, BlockState state) {
		super(CeruleanBlockEntities.PIPE, pos, state);
		updateSip(state);
	}

	public void updateSip(BlockState state) {
		this.sipRate = SIP_RATES.getOrDefault(state.getBlock(), 100);
	}

	public void clientTick(World world, BlockPos pos, BlockState state) {
		if (!current.empty()) {
			Random random = world.getRandom();
			for (Direction dir : Util.DIRECTIONS) {
				if (state.get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
					if (dir != inputDir) {
						float backoff = dir.getOpposite() == inputDir ? -0.5f : 0f;
						float x = pos.getX() + 0.5f + dir.getOffsetX() * backoff + WellBlockEntity.skew(random, 0.3f);
						float y = pos.getY() + 0.5f + dir.getOffsetY() * backoff + WellBlockEntity.skew(random, 0.3f);
						float z = pos.getZ() + 0.5f + dir.getOffsetZ() * backoff + WellBlockEntity.skew(random, 0.3f);
						float vx = dir.getOffsetX() * 0.2f + WellBlockEntity.skew(random, 0.05f);
						float vy = dir.getOffsetY() * 0.2f + WellBlockEntity.skew(random, 0.05f);
						float vz = dir.getOffsetZ() * 0.2f + WellBlockEntity.skew(random, 0.05f);
						StarParticleType star = WellBlockEntity.createParticle(current, true, random);
						world.addParticle(star, x, y, z, vx, vy, vz);
					}
				}
			}
			for (Direction dir : Direction.values()) {
				if (isSpewing(dir) && spews.containsKey(dir)) {
					SpewStatus status = spews.get(dir);
					FlowState spewed = status.flow;
					BlockPos actPos = pos.offset(dir);
					if (status.processing) {
						if (world.getRandom().nextInt(2) == 0) {
							float x = actPos.getX() + 0.5f + WellBlockEntity.skew(random, 1.25f);
							float y = actPos.getY() + 0.5f + WellBlockEntity.skew(random, 1.25f);
							float z = actPos.getZ() + 0.5f + WellBlockEntity.skew(random, 1.25f);
							float vx = WellBlockEntity.skew(random, 0.5f);
							float vy = WellBlockEntity.skew(random, 0.5f);
							float vz = WellBlockEntity.skew(random, 0.5f);
							world.addParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, vx, vy, vz);
						}
					}
					if (status.processing && !spewed.empty()) {
						for (int i = 0; i < Math.max(1, spewed.pressure() / 1000); i++) {
							float x = pos.getX() + 0.5f + dir.getOffsetX() * 0.5f + WellBlockEntity.skew(random, 0.3f);
							float y = pos.getY() + 0.5f + dir.getOffsetY() * 0.5f + WellBlockEntity.skew(random, 0.3f);
							float z = pos.getZ() + 0.5f + dir.getOffsetZ() * 0.5f + WellBlockEntity.skew(random, 0.3f);
							float vx = dir.getOffsetX() * 0.2f + WellBlockEntity.skew(random, 0.05f);
							float vy = dir.getOffsetY() * 0.2f + WellBlockEntity.skew(random, 0.05f);
							float vz = dir.getOffsetZ() * 0.2f + WellBlockEntity.skew(random, 0.05f);
							StarParticleType star = WellBlockEntity.createParticle(random.nextBoolean() ? spewed : current, true, random);
							world.addParticle(star, x, y, z, vx, vy, vz);
						}
					} else {
						WellBlockEntity.spew(world, pos, dir, current);
					}
				}
			}
		}
	}

	public void tick(World world, BlockPos pos, BlockState state) {
		updateFlow();
		for (Direction dir : Direction.values()) {
			if (isSpewing(dir)) {
				if (!spews.containsKey(dir)) {
					markDirty();
				}
				SpewStatus status = spews.computeIfAbsent(dir, k -> new SpewStatus());
				updateRecipe(dir, status);
			} else {
				spews.remove(dir);
			}
		}
	}

	@SuppressWarnings("deprecation")
	private void updateFlow() {
		BlockState state = getCachedState();
		threshold = threshold * 18 / 20;
		updateNext();
		Direction bestDir = null;
		FlowState bestFlow = FlowState.NONE;
		for (Direction dir : Util.DIRECTIONS) {
			if (state.get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
				BlockEntity be = world.getBlockEntity(pos.offset(dir));
				if (be instanceof FlowOutreach flow) {
					FlowState fs = flow.getExportedState(dir.getOpposite());
					if (fs.pressure() > bestFlow.pressure()) {
						if (shouldConnect(state, be.getCachedState())) {
							bestFlow = fs;
							bestDir = dir;
						}
					}
				} else if (world.getBlockEntity(pos.offset(dir, 2)) instanceof FlowOutreach flow) {
					FlowState fs = flow.getDistantExportedState(dir.getOpposite());
					if (fs.pressure() > bestFlow.pressure()) {
						bestFlow = fs;
						bestDir = dir; 
					}
				}
			}
		}
		int connections = getConnectionCount(getCachedState());
		bestFlow = depressure(bestFlow, connections, getCachedState());
		if (inputDir != null) {
			if (bestDir == inputDir && bestFlow.equals(current)) {
				return;
			}
			if (!world.isChunkLoaded(pos.offset(inputDir, 2)) && current.pressure() >= bestFlow.pressure()) {
				return;
			}
			inputDir = bestDir;
		}
		if (bestFlow.empty() && current.empty()) {
			return;
		}
		if (threshold > 0 && bestFlow.pressure() < threshold) {
			return;
		}
		if (bestDir == null) {
			threshold = current.pressure() * 2;
		} else {
			threshold = 0;
		}
		current = bestFlow;
		inputDir = bestDir;
		markDirty();
	}

	private float getSipSplit(Direction dir) {
		BlockState state = getCachedState();
		int myWeight = getConnectionSipWeight(dir);
		if (myWeight == 0) {
			return 0;
		}
		int totalWeight = 0;
		for (Direction d : Util.DIRECTIONS) {
			totalWeight += getConnectionSipWeight(d);
		}
		if (totalWeight == 0) {
			return 0;
		}

		return myWeight / (float) totalWeight;
	}

	private int getConnectionSipWeight(Direction dir) {
		if (dir == inputDir) {
			return 0;
		}
		if (getCachedState().get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
			BlockEntity be = world.getBlockEntity(pos.offset(dir));
			if (be instanceof PipeBlockEntity target) {
				return target.getSipWeight();
			}
			return 100;
		} else if (isSpewing(dir)) {
			return 100;
		}
		return 0;
	}

	private int getSipWeight() {
		return this.sipRate;
	}

	private static boolean shouldConnect(BlockState state, BlockState other) {
		if (state.isOf(other.getBlock())) {
			return true;
		}

		if (PipeBlock.exclusiveType(state) && PipeBlock.exclusiveType(other)) {
			return false;
		}

		return true;
	}

	private void updateRecipe(Direction dir, SpewStatus status) {
		FlowState lastSpew = status.flow;
		FlowState spewed = lastSpew;
		BrushRecipe activeRecipe = status.recipe;
		int recipeProgress = status.progress;
		boolean lastProcessing = activeRecipe != null;
		if (!current.empty()) {
			FlowState opposing = world.getBlockEntity(pos.offset(dir, 2), CeruleanBlockEntities.PIPE)
				.filter(p -> p.isSpewing(dir.getOpposite()))
				.map(p -> p.getExportedState(dir.getOpposite()))
				.orElse(FlowState.NONE);
			// Only process recipes with combining inputs from one side
			if (!opposing.empty() && dir.getDirection() == AxisDirection.POSITIVE) {
				return;
			}
			PigmentInventory inventory = new PigmentInventory(current, opposing, world, pos.offset(dir), dir);
			inventory.recipeProgress = recipeProgress;
			if (activeRecipe != null) {
				if (!activeRecipe.matches(inventory.asInput(), world)) {
					activeRecipe = null;
					spewed = FlowState.NONE;
				}
			}
			if (activeRecipe == null) {
				inventory.recipeProgress = 0;
				activeRecipe = BrushRecipes.getFirstValid(inventory);
				recipeProgress = 0;
			}
			if (activeRecipe != null) {
				recipeProgress++;
				if (recipeProgress >= activeRecipe.getCraftTime()) {
					activeRecipe.craft(inventory);
					recipeProgress = 0;
				}
				spewed = activeRecipe.getProcessedFlow(current, recipeProgress);
			} else {
				activeRecipe = null;
				spewed = FlowState.NONE;
			}
		} else {
			activeRecipe = null;
			spewed = FlowState.NONE;
		}

		status.flow = spewed;
		status.recipe = activeRecipe;
		status.progress = recipeProgress;
		if (!lastSpew.equals(spewed) || (lastProcessing != (activeRecipe != null))) {
			markDirty();
		}
	}

	private boolean isSpewing(Direction dir) {
		if (inputDir == dir) {
			return false;
		}
		BlockState state = getCachedState();
		if (state.get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
			boolean connect = PipeBlock.canConnect(state, world.getBlockState(pos.offset(dir)), dir.getOpposite());
			if (!connect) {
				return true;
			}
		}
		return false;
	}

	public static int getConnectionCount(BlockState state) {
		int c = 0;
		for (Direction dir : Util.DIRECTIONS) {
			if (state.get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
				// Real
				c++;
			}
		}
		return c;
	}

	@Override
	public void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
		super.readNbt(nbt, registryLookup);
		if (nbt.contains("Input")) {
			inputDir = Direction.byId(nbt.getInt("Input"));
		}
		if (nbt.contains("Flow")) {
			current = FlowState.fromNbt(nbt.getCompound("Flow"));
		}
		if (nbt.contains("Spewed")) {
			spews.clear();
			NbtCompound spewed = nbt.getCompound("Spewed");
			for (Direction dir : Direction.values()) {
				if (spewed.contains(dir.asString())) {
					NbtCompound comp = spewed.getCompound(dir.asString());
					SpewStatus status = new SpewStatus();
					status.flow = FlowState.fromNbt(comp.getCompound("Flow"));
					status.processing = comp.getBoolean("Processing");
					spews.put(dir, status);
				}
			}
		}
	}

	@Override
	public void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
		if (inputDir != null) {
			nbt.putInt("Input", inputDir.getId());
		}
		nbt.put("Flow", current.toNbt());
	}

	@Override
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
		NbtCompound nbt = new NbtCompound();
		NbtCompound spewed = new NbtCompound();
		for (Direction dir : Direction.values()) {
			if (isSpewing(dir)) {
				SpewStatus status = spews.get(dir);
				if (status != null) {
					NbtCompound comp = new NbtCompound();
					comp.put("Flow", status.flow.toNbt());
					comp.putBoolean("Processing", status.recipe != null);
					spewed.put(dir.asString(), comp);
				}
			}
		}
		nbt.put("Spewed", spewed);
		writeNbt(nbt, registryLookup);
		return nbt;
	}

	public static FlowState depressure(FlowState state, int connections, BlockState blockState) {
		boolean efficient = PipeBlock.isEfficient(blockState);
		if (state.empty()) {
			return state;
		}
		int pressure = state.pressure();
		Brightness brightness = state.resource().getBrightness();
		if (brightness == Brightness.DIM) {
			if (efficient) {
				pressure = pressure * 29 / 30;
			} else {
				pressure = pressure * 19 / 20;
			}
		}
		int removal = switch (brightness) {
			case BRILLIANT -> 1;
			case CANDESCENT -> 4;
			case INNOCUOUS -> 7;
			case WANING -> 11;
			case DIM -> 3;
		};
		if (!efficient) {
			removal += 15;
		}
		return new FlowState(state.resource(), pressure - removal);
	}

	private void updateNext() {
		long time = world.getTime();
		if (next == null || time > lastUpdate) {
			lastUpdate = time;
			next = current;
		}
	}

	@Override
	public FlowState getExportedState(Direction dir) {
		updateNext();

		if (dir == inputDir) {
			return FlowState.NONE;
		}

		if (getCachedState().get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
			return next.scaled(getSipSplit(dir));
		}

		return FlowState.NONE;
	}

	@Override
	public FlowState getDistantExportedState(Direction dir) {
		if (isSpewing(dir)) {
			SpewStatus spew = spews.get(dir);
			if (spew != null && spew.recipe != null) {
				return spew.recipe.getProcessedFlow(current, spew.progress);
			}
		}
		return FlowState.NONE;
	}

	@Override
	public FlowState getAnyFlow() {
		return current;
	}

	public FlowState getFlow() {
		return current;
	}

	public boolean isProcessingRecipe() {
		for (SpewStatus spew : spews.values()) {
			if (spew != null && spew.recipe != null) {
				return true;
			}
		}
		return false;
	}

	public static class SpewStatus {
		public FlowState flow = FlowState.NONE;
		private BrushRecipe recipe;
		private int progress;
		// Client
		private boolean processing;
	}
}
