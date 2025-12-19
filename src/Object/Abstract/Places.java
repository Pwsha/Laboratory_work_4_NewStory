package Object.Abstract;

import Enums.TypeWorld;
import Records.WorldData;

public abstract class Places {
    protected String name;
//    protected Size size;
    public TypeWorld type;
    private WorldData data;

    public String getName() {
        return name;
    }

//    public void permCalm() {
//        int calm = 0;
//        switch (type.getWorldType()) {
//            case "Infected" -> calm = -5;
//            case "Dark" -> calm = -3;
//            case "Normal" -> calm = 0;
//            case "Shine" -> calm = 1;
//            case "Rainbow" -> calm = 3;
//            case "Gold" -> calm = 5;
//        }
//    }
//    public Size getSize() {
//        return size;
//    }
}
