package morph.avaritia.util;

@FunctionalInterface
public interface TriConsumer<L, M, R> {
   void accept(L var1, M var2, R var3);
}
