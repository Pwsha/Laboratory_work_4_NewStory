package Object;

import Object.Abstract.Places;
import Records.WorldData;
import Interface.WorldProperty;

import java.util.Objects;

public final class World extends Places implements WorldProperty{
    private WorldData data;

    public World(){
        this.data = WorldData.createRandom();
    }


    public void getCalm(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("*В начале " + data.type() + " " + data.name() + " имеет спокойствие " + data.calmness() + "*");
    }

    public void getNewCalm(){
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

    public void worldAgony(){
        int calm = -100;
        this.data = new WorldData(
                data.name(), data.type(), data.calmness() + calm
        );
        System.out.print("*" + data.type() + " " + data.name() + " пришёл в ярость*");
    }

    public void broke(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("*" + data.type() + " " + data.name() + " ломается на глазах*");
    }

    public void happy(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        System.out.print("*" + data.type() + " " + data.name() + " переполнен счастьем*");
    }

    public int worldCalm(){
        this.data = new WorldData(
                data.name(), data.type(), data.calmness()
        );
        return data.calmness();
    }

    // Проверка на спокойствие
    public int endingWorld(World p1){
        if (p1.worldCalm() >= 9){
            return 2;
        } else if (p1.worldCalm() <= 6) {
            return 1;
        }else {
            return 0;
        }
    }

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

    @Override
    public String getName() {
        return "";
    }
}
