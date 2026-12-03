package morph.avaritia.compat.thaumcraft;

import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.common.lib.events.EssentiaHandler;
import thaumcraft.common.tiles.crafting.TileInfusionMatrix;

public class TileInfinityRunicMatrix extends TileInfusionMatrix {
    private static final int MAX_ESSENTIA_PER_TICK = 256;
    private boolean cycledThisTick;
    private long nextExtraCycle;
    private int dustActivationTicks;

    public void requestDustActivation() {
        if (world != null && !world.isRemote && !active && !crafting) {
            dustActivationTicks = 200;
            activateWhenReady();
        }
    }

    private void activateWhenReady() {
        if (dustActivationTicks <= 0 || world.isRemote) return;
        if (active || crafting) {
            dustActivationTicks = 0;
            return;
        }
        if (!validLocation()) {
            dustActivationTicks--;
            return;
        }
        dustActivationTicks = 0;
        active = true;
        checkSurroundings = true;
        world.playSound(null, pos, SoundsTC.craftstart, SoundCategory.BLOCKS, 0.5F, 1.0F);
        markDirty();
        syncTile(false);
    }

    @Override
    public void update() {
        if (world == null) return;
        if (!world.isRemote) activateWhenReady();
        cycledThisTick = false;
        super.update();
        if (!world.isRemote && active && crafting && !cycledThisTick && world.getTotalWorldTime() >= nextExtraCycle && validLocation()) {
            craftCycle();
            markDirty();
        }
    }

    @Override
    public void craftCycle() {
        if (world == null || world.isRemote || !active || !crafting || !validLocation()) return;
        cycledThisTick = true;
        AspectList required = getAspects();
        int previous = required == null ? 0 : required.visSize();
        super.craftCycle();
        if (!active || !crafting || required == null || required != getAspects() || previous <= 0) return;
        if (required.visSize() != previous - 1) {
            nextExtraCycle = world.getTotalWorldTime() + 5;
            return;
        }
        nextExtraCycle = 0;

        int budget = MAX_ESSENTIA_PER_TICK - 1;
        boolean changed = false;
        for (Aspect aspect : required.getAspects()) {
            if (aspect == null) continue;
            while (budget > 0 && required.getAmount(aspect) > 0) {
                if (!EssentiaHandler.drainEssentia(this, aspect, null, 12, 0)) {
                    nextExtraCycle = world.getTotalWorldTime() + 5;
                    if (changed) { markDirty(); syncTile(false); }
                    return;
                }
                required.reduce(aspect, 1);
                budget--;
                changed = true;
            }
            if (budget == 0) break;
        }
        if (changed) { markDirty(); syncTile(false); }
    }
}
