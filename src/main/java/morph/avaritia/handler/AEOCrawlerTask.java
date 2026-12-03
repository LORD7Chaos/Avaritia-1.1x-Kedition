package morph.avaritia.handler;

import java.util.Set;
import morph.avaritia.util.ToolHelper;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AEOCrawlerTask {
   final World world;
   final EntityPlayer player;
   final ItemStack stack;
   final int steps;
   final BlockPos origin;
   final boolean leaves;
   final boolean force;
   final Set<BlockPos> posChecked;

   AEOCrawlerTask(World world, EntityPlayer player, ItemStack stack, BlockPos origin, int steps, boolean leaves, boolean force, Set<BlockPos> posChecked) {
      this.world = world;
      this.player = player;
      this.stack = stack;
      this.origin = origin;
      this.steps = steps;
      this.leaves = leaves;
      this.force = force;
      this.posChecked = posChecked;
   }

   void tick() {
      IBlockState originState = this.world.getBlockState(this.origin);
      Block originBlock = originState.getBlock();
      if (this.force || !originBlock.isAir(originState, this.world, this.origin)) {
         ToolHelper.removeBlockWithDrops(this.player, this.stack, this.world, this.origin, null, ToolHelper.materialsAxe);
         if (this.steps != 0) {
            for (EnumFacing dir : EnumFacing.VALUES) {
               BlockPos stepPos = this.origin.offset(dir);
               if (!this.posChecked.contains(stepPos)) {
                  IBlockState stepState = this.world.getBlockState(stepPos);
                  Block stepBlock = stepState.getBlock();
                  boolean log = stepBlock.isWood(this.world, stepPos);
                  boolean leaf = stepBlock.isLeaves(stepState, this.world, stepPos);
                  if (log || leaf) {
                     int steps = this.steps - 1;
                     steps = leaf ? (this.leaves ? steps : 3) : steps;
                     AvaritiaEventHandler.startCrawlerTask(this.world, this.player, this.stack, stepPos, steps, leaf, false, this.posChecked);
                     this.posChecked.add(stepPos);
                  }
               }
            }
         }
      }
   }
}
