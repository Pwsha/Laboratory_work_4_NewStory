package Object;

import Enums.Property;
import Enums.TypeWorld;
import Records.WorldData;
import Interface.WorldProperty;

import java.util.Objects;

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

    public void showName(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("(" + data.type() + " " + data.name() + ")");
    }

//    public boolean endingWorld(World p1){
//        this.data = new WorldData(
//                data.name(), data.type(), data.calmness()
//        );
//        return p1.
//    }

    // Геттеры
    public WorldData getData() { return data; }
    public String getName() { return data.name(); }
    public int GetCalm() { return data.calmness(); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        World world = (World) obj;
        return Objects.equals(data, world.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

    @Override
    public String toString() {
        return String.format(
                "Мир [%s] | Тип: %s | Спокойствие: %d",
                data.name(), data.type(), data.calmness()
        );
    }
}
