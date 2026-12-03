package morph.avaritia.container.slot;

import java.util.List;
import java.util.function.Supplier;
import morph.avaritia.Avaritia;
import morph.avaritia.util.TimeTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ScrollingFakeSlot extends FakeSlot {
   private final Supplier<List<ItemStack>> stacksSupplier;
   private TimeTracker tracker = new TimeTracker();
   private int index = 0;

   public ScrollingFakeSlot(int xPosition, int yPosition, Supplier<List<ItemStack>> stacksSupplier) {
      super(xPosition, yPosition);
      this.stacksSupplier = stacksSupplier;
   }

   @Override
   public ItemStack getStack() {
      if (Avaritia.proxy.isClient() && this.stacksSupplier.get() != null && this.stacksSupplier.get().size() > 0) {
         World world = Avaritia.proxy.getClientWorld();
         List<ItemStack> stacks = this.stacksSupplier.get();
         if (this.tracker.hasDelayPassed(world, 25)) {
            this.index++;
            if (this.index > stacks.size() - 1) {
               this.index = 0;
            }

            this.tracker.markTime(world);
         }

         return stacks.get(this.index);
      } else {
         return ItemStack.EMPTY;
      }
   }
}
