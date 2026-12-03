package morph.avaritia.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ContainerCustomWorkbench extends ContainerWorkbench {
   public BlockPos field_178145_h;
   public World worldObj;

   public ContainerCustomWorkbench(InventoryPlayer inv, World world, BlockPos pos) {
      super(inv, world, pos);
      this.field_178145_h = pos;
      this.worldObj = world;
   }

   public boolean canInteractWith(EntityPlayer player) {
      return !this.worldObj.isAirBlock(this.field_178145_h) && player.getDistanceSq(this.field_178145_h) <= 64.0;
   }
}
