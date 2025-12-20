package Enums;

import java.util.Random;

public enum TypeWorld {
    Infected("Infected"),
    Dark("Dark"),
    Normal("Normal"),
    Shine("Shine"),
    Rainbow("Rainbow"),
    Gold("Gold");

    private final String typeName;
    private static final Random RANDOM = new Random();
    private static final TypeWorld[] VALUES = values();

    TypeWorld(String typeName) {
        this.typeName = typeName;
    }

    public String getWorldType() {
        return this.typeName;
    }

    public static TypeWorld getRandomType() {
        return VALUES[RANDOM.nextInt(VALUES.length)];
    }
}
