package Object;

import Enums.Property;
import Interface.AliveNames;
import Object.Abstract.Object;

import java.util.Random;

public final class Alive_sub extends Object implements AliveNames {
    public Alive_sub(){
        getType();
        getProp();
    }

    protected void getProp(){
        this.property = Property.getRandomProp();
    }

    @Override
    protected void getType() {
        Random random = new Random();
        int randomindex = random.nextInt(Types.length);
        this.name = Types[randomindex];
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Alive_sub traveller = (Alive_sub) obj;
        return name == traveller.name &&
                java.util.Objects.equals(property, traveller.property);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, property);
    }

    @Override
    public String toString() {
        return String.format("Traveller{name='%s', property=%s}",
                name, property);
    }

    @Override
    protected void getName() {
    }

    @Override
    protected void getDisaster() {
    }

    @Override
    public void getNameVoice() {
    }
}
