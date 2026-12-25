package morph.avaritia.factory;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.common.Loader;

public final class RecipeScript {
    public static final String NAME = "scripts/avaritia_recipe_factory.zs";

    private RecipeScript() {
    }

    private static File file() {
        return new File(Loader.instance().getConfigDir().getParentFile(), NAME);
    }

    private static List<String> read() throws IOException {
        File file = file();
        return file.isFile() ? new ArrayList<>(Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) : new ArrayList<>();
    }

    private static void write(List<String> lines) throws IOException {
        File file = file();
        Files.createDirectories(file.getParentFile().toPath());
        Files.write(file.toPath(), lines, StandardCharsets.UTF_8);
    }

    public static void add(String line, String key) throws IOException {
        List<String> lines = read();
        lines.add(line + " // add " + key);
        write(lines);
    }

    public static void remove(String line, String key) throws IOException {
        List<String> lines = read();
        lines.removeIf(old -> old.endsWith(" // add " + key));
        String removal = line + " // remove " + key;
        if (!lines.contains(removal)) {
            lines.add(removal);
        }
        write(lines);
    }
}
