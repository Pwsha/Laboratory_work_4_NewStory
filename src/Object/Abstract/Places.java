package Object.Abstract;

import Enums.TypeWorld;
import Records.WorldData;

public abstract class Places {
    protected String name;
    public TypeWorld type;
    private WorldData data;

    public String getName() {
        return name;
    }
}
