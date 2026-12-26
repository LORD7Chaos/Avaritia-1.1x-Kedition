package morph.avaritia.compat.thermal;

public interface IAvaritiaTiered {
    int avaritia$getTier();
    void avaritia$setTier(int tier);
    void avaritia$upgrade(int tier);
    void avaritia$convert(int tier);
}
