package morph.avaritia.compat.farmersdelight.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockHay;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockDecor extends Block {
    public BlockDecor(Material material, SoundType sound, float hardness) {
        super(material);
        setSoundType(sound);
        setHardness(hardness);
        setResistance(3.0F);
    }

    public static class Bale extends BlockHay {
        public Bale() {
            setHardness(0.5F);
            setSoundType(SoundType.PLANT);
        }
    }
}
