package Records;

import Enums.TypeWorld;

public record WorldData(
        String name,
        TypeWorld type,
        int calmness
) {
    public static WorldData createRandom() {
        String[] names = {
                "Мир сновидений",
                "Мир удивительных существ",
                "Мир 'Далёкие дали'",
                "Мир загадка"
        };

        return new WorldData(
                names[new java.util.Random().nextInt(names.length)],
                TypeWorld.getRandomType(),
                8 + (int)(Math.random() * 5)
        );
    }
}
