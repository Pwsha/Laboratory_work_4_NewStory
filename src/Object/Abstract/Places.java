package Object.Abstract;

import Enums.TypeWorld;
import Records.WorldData;

public abstract class Places {
    protected String name;
    public TypeWorld type;
    private WorldData data;

    public abstract String getName();
}
