package Object;

import Enums.Property;
import Interface.AliveNames;
import Object.Abstract.Object;

import java.util.Random;

public final class Hero extends Object implements AliveNames {

    public Hero(){
        getName();
        getProp();
    }

    protected void getProp(){
        this.property = Property.getRandomProp();
    }

    @Override
    protected void getType() {
    }

    @Override
    protected void getName() {
        Random random = new Random();
        int randomindex = random.nextInt(Names.length);
        this.name = Names[randomindex];
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Hero hero = (Hero) obj;
        return name == hero.name &&
                java.util.Objects.equals(property, hero.property);
    }


    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, property);
    }

    @Override
    public String toString() {
        return String.format("Hero{name='%s', property=%s}",
                name, property);
    }

    @Override
    protected void getDisaster() {

    }

    @Override
    public void getNameVoice() {
    }
}
