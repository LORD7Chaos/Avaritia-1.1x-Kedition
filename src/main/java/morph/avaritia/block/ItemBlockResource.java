package morph.avaritia.block;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemBlockResource extends ItemBlock {
   public ItemBlockResource(Block block) {
      super(block);
      this.setHasSubtypes(true);
      this.setMaxDamage(0);
      this.setNoRepair();
      this.setRegistryName("block_resource");
   }

   public int getMetadata(int damage) {
      return damage;
   }

   @Override
   public String getTranslationKey(ItemStack stack) {
      return "tile.avaritia:block_resource." + BlockResource.Type.byMetadata(stack.getMetadata()).getName();
   }
}
