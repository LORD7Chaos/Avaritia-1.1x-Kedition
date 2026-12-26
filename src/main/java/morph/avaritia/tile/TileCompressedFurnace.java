package morph.avaritia.tile;

import morph.avaritia.block.BlockCompressedFurnace;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class TileCompressedFurnace extends TileEntityFurnace {
   private int tier() {
      return this.getBlockType() instanceof BlockCompressedFurnace ? ((BlockCompressedFurnace)this.getBlockType()).tier : 1;
   }

   @Override
   public String getName() {
      if (this.hasCustomName()) {
         return super.getName();
      }
      switch (this.tier()) {
         case 3: return "container.triple_compressed_furnace";
         case 2: return "container.double_compressed_furnace";
         default: return "container.compressed_furnace";
      }
   }

   @Override
   public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
      return oldState.getBlock() != newState.getBlock();
   }

   @Override
   public void update() {
      boolean wasBurning = this.isBurning();
      boolean dirty = false;
      if (wasBurning) {
         this.setField(0, this.getField(0) - 1);
      }
      if (!this.world.isRemote) {
         ItemStack fuel = this.getStackInSlot(1);
         if (this.isBurning() || !fuel.isEmpty() && !this.getStackInSlot(0).isEmpty()) {
            if (!this.isBurning() && this.canSmelt()) {
               int burnTime = getItemBurnTime(fuel);
               this.setField(0, burnTime);
               this.setField(1, burnTime);
               if (this.isBurning()) {
                  dirty = true;
                  if (!fuel.isEmpty()) {
                     Item item = fuel.getItem();
                     fuel.shrink(1);
                     if (fuel.isEmpty()) {
                        this.setInventorySlotContents(1, item.getContainerItem(fuel));
                     }
                  }
               }
            }
            if (this.isBurning() && this.canSmelt()) {
               int cook = this.getField(2) + 1;
               this.setField(2, cook);
               if (cook == this.getField(3)) {
                  this.setField(2, 0);
                  this.setField(3, this.getCookTime(this.getStackInSlot(0)));
                  this.smeltItem();
                  this.smeltExtraItems();
                  dirty = true;
               }
            } else {
               this.setField(2, 0);
            }
         } else if (!this.isBurning() && this.getField(2) > 0) {
            this.setField(2, MathHelper.clamp(this.getField(2) - 2, 0, this.getField(3)));
         }
         if (wasBurning != this.isBurning()) {
            dirty = true;
            IBlockState state = this.world.getBlockState(this.pos);
            if (state.getBlock() instanceof BlockCompressedFurnace) {
               this.world.setBlockState(this.pos, state.withProperty(BlockCompressedFurnace.LIT, this.isBurning()), 3);
            }
         }
      }
      if (dirty) {
         this.markDirty();
      }
   }

   private void smeltExtraItems() {
      int items = ConfigHandler.compressedFurnaceItems(this.tier());
      for (int i = 1; i < items && this.canSmelt(); i++) {
         if (ConfigHandler.compressedFurnaceBatchUsesFuel) {
            int cost = this.getCookTime(this.getStackInSlot(0));
            if (this.getField(0) < cost) {
               return;
            }
            this.setField(0, this.getField(0) - cost);
         }
         this.smeltItem();
      }
   }

   private boolean canSmelt() {
      ItemStack input = this.getStackInSlot(0);
      if (input.isEmpty()) {
         return false;
      }
      ItemStack result = FurnaceRecipes.instance().getSmeltingResult(input);
      if (result.isEmpty()) {
         return false;
      }
      ItemStack output = this.getStackInSlot(2);
      if (output.isEmpty()) {
         return true;
      }
      if (!output.isItemEqual(result)) {
         return false;
      }
      int total = output.getCount() + result.getCount();
      return total <= this.getInventoryStackLimit() && total <= output.getMaxStackSize();
   }

   @Override
   public void smeltItem() {
      if (!this.canSmelt()) {
         return;
      }
      ItemStack input = this.getStackInSlot(0);
      ItemStack result = FurnaceRecipes.instance().getSmeltingResult(input);
      ItemStack output = this.getStackInSlot(2);
      if (output.isEmpty()) {
         this.setInventorySlotContents(2, result.copy());
      } else if (output.getItem() == result.getItem()) {
         output.grow(result.getCount());
      }
      ItemStack fuel = this.getStackInSlot(1);
      if (input.getItem() == Item.getItemFromBlock(Blocks.SPONGE) && input.getMetadata() == 1 && !fuel.isEmpty() && fuel.getItem() == Items.BUCKET) {
         this.setInventorySlotContents(1, new ItemStack(Items.WATER_BUCKET));
      }
      input.shrink(1);
   }
}
