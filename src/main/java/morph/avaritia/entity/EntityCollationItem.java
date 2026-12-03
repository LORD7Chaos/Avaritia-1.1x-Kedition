package morph.avaritia.entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.Event.Result;

@Deprecated
public class EntityCollationItem extends EntityItem {
   public static final String ITEMTAG = "item";

   public EntityCollationItem(World world, double x, double y, double z, Collection<ItemStack> items) {
      super(world, x, y, z);
      ItemStack watchstack = new ItemStack(Blocks.BEDROCK);
      NBTTagCompound tag = new NBTTagCompound();
      NBTTagList itemlist = new NBTTagList();

      for (ItemStack stack : items) {
         NBTTagCompound itemtag = stack.writeToNBT(new NBTTagCompound());
         itemlist.appendTag(itemtag);
      }

      tag.setTag("item", itemlist);
      watchstack.setTagCompound(tag);
      this.setItem(watchstack);
      this.lifespan = 18000;
      this.setPickupDelay(20);
      this.isImmuneToFire = true;
   }

   public EntityCollationItem(World world, double x, double y, double z, ItemStack stack) {
      super(world, x, y, z, stack);
   }

   public EntityCollationItem(World world, double x, double y, double z) {
      super(world, x, y, z);
   }

   public EntityCollationItem(World world) {
      super(world);
   }

   public void onUpdate() {
      super.onUpdate();
      ItemStack stack = this.getItem();
      NBTTagList list = stack.getTagCompound().getTagList("item", 10);
      if (list.tagCount() == 0) {
         this.setDead();
      }
   }

   public void onCollideWithPlayer(EntityPlayer player) {
      if (!this.world.isRemote) {
         if (this.cannotPickup()) {
            return;
         }

         EntityItemPickupEvent event = new EntityItemPickupEvent(player, this);
         if (MinecraftForge.EVENT_BUS.post(event)) {
            return;
         }

         String owner = this.getOwner();
         ItemStack basestack = this.getItem();
         NBTTagList list = basestack.getTagCompound().getTagList("item", 10);
         List<Integer> removed = new ArrayList<>();

         for (int i = 0; i < list.tagCount(); i++) {
            ItemStack itemstack = new ItemStack(list.getCompoundTagAt(i));
            if (!this.cannotPickup()
               && (owner == null || this.lifespan - this.getAge() <= 200 || owner.equals(player.getDisplayName()))
               && (event.getResult() == Result.ALLOW || player.inventory.addItemStackToInventory(itemstack))) {
               FMLCommonHandler.instance().firePlayerItemPickupEvent(player, this, itemstack);
               player.addStat(StatList.getObjectUseStats(itemstack.getItem()), itemstack.getCount());
               if (itemstack.isEmpty()) {
                  removed.add(i);
               }
            }
         }

         for (int i = removed.size() - 1; i >= 0; i--) {
            list.removeTag(removed.get(i));
         }
         if (list.tagCount() == 0) {
            this.setDead();
         }

         this.setItem(basestack);
      }
   }
}
