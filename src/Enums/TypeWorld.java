package Enums;

import java.util.Random;

public enum TypeWorld {
    Infected("Infected",1),
    Dark("Dark",2),
    Normal("Normal",3),
    Shine("Shine",4),
    Rainbow("Rainbow",5),
    Gold("Gold",6);

    private final String typeName;
    private final int id;
    private static final Random RANDOM = new Random();
    private static final TypeWorld[] VALUES = values();

    TypeWorld(String typeName, int id) {
        this.typeName = typeName;
        this.id = id;
    }

    public String getWorldType() {
        return this.typeName;
    }

    public int getId() {
        return this.id;
    }

    public static TypeWorld getRandomType() {
        return VALUES[RANDOM.nextInt(VALUES.length)];
    }

    public enum WorldRecap {
        Plus, Minus, Normal
    }
}
