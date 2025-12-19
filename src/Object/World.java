package Object;

import Enums.TypeWorld;
import Records.WorldData;
import Interface.WorldProperty;

public class World implements WorldProperty{
    private WorldData data;
    public TypeWorld.WorldRecap rep;


    public World(){
        this.data = WorldData.createRandom();
    }

    public World(WorldData data){
        this.data = data;
    }

    public void getCalm(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("*В начале " + data.type() + " " + data.name() + " имеет спокойствие " + data.calmness() + "*");
    }

    public void getnewCalm(){
        int calm = (int) (-2 + (Math.random() * 4));
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()+calm
        );
        if (data.calmness()+calm == data.calmness()){
            System.out.print("*" + data.type() + " " + data.name() + " спокоен*");
        }
        if (data.calmness()+calm > data.calmness()){
            System.out.print("*" + data.type() + " " + data.name() + " радуется*");
        }
        if (data.calmness()+calm < data.calmness()){
            System.out.print("*" + data.type() + " " + data.name() + " напряжён*");
        }
    }

    public void minusCalm(){
        int minus = (int) (-1 + (Math.random() * -4));
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()+minus
        );
        System.out.print("*Тревожность " + data.name() + " поднялась*");
    }

    public void showCalm(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("*Cпокойствие " + data.name() + " = " + data.calmness() + "*");
    }
}
