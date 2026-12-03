package morph.avaritia.container.slot;

import codechicken.lib.inventory.InventorySimple;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;

public class FakeSlot extends OutputSlot {
   public FakeSlot(int xPosition, int yPosition) {
      super(new InventorySimple(1), 0, xPosition, yPosition);
   }

   public ItemStack getStack() {
      return new ItemStack(Blocks.BARRIER);
   }

   public void putStack(ItemStack stack) {
   }

   public boolean canTakeStack(EntityPlayer playerIn) {
      return false;
   }
}
