package morph.avaritia.container.slot;

import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public class StaticFakeSlot extends FakeSlot {
   private final Supplier<ItemStack> stackSupplier;

   public StaticFakeSlot(int xPosition, int yPosition, Supplier<ItemStack> stackSupplier) {
      super(xPosition, yPosition);
      this.stackSupplier = stackSupplier;
   }

   @Nullable
   @Override
   public ItemStack getStack() {
      return this.stackSupplier.get();
   }
}
