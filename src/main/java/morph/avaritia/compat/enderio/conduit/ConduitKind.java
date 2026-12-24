package morph.avaritia.compat.enderio.conduit;

public enum ConduitKind {
    POWER("conduit_power"),
    FLUID("conduit_fluid"),
    ITEM("conduit_item");

    public final String id;

    ConduitKind(String id) {
        this.id = id;
    }
}
