package Enums;

import java.util.Random;

public enum Ending {
    Happy("Happy"), Bad("Bad");

    private final static Random RANDOM = new Random();
    private final static Ending[] VALUES = values();
    private final String ENDING;
    Ending(String end){
        this.ENDING = end;
    }

    public static Ending getrandomEnd(){
        return VALUES[RANDOM.nextInt(VALUES.length)];
    }

    public String getEND() {
        return ENDING;
    }
}
