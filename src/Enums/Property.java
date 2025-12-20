package Enums;

import java.util.Random;

public enum Property {
    Ugli("Ugli"), Normal("Normal"), Happy("Happy");

    private final String PROPERTY;
    private final static Random RANDOM = new Random();
    private final static Property[] VALUES = values();
    Property(String prop){
        this.PROPERTY = prop;
    }

    public static Property getRandomProp(){
        return VALUES[RANDOM.nextInt(VALUES.length)];
    }

    public String getPROP() {
        return PROPERTY;
    }
}
