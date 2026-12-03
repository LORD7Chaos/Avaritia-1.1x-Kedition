package morph.avaritia.util;

import net.minecraft.world.World;

public class TimeTracker {
   private long lastMark = Long.MIN_VALUE;

   public boolean hasDelayPassed(World world, int delay) {
      long currentTime = world.getTotalWorldTime();
      if (currentTime < this.lastMark) {
         this.lastMark = currentTime;
         return false;
      } else if (this.lastMark + delay <= currentTime) {
         this.lastMark = currentTime;
         return true;
      } else {
         return false;
      }
   }

   public void markTime(World world) {
      this.lastMark = world.getTotalWorldTime();
   }
}
