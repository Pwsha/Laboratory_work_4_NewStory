package Object;

import Object.Abstract.Object;
import Interface.AliveNames;

import java.util.Random;

public final class Disaster extends Object implements AliveNames {

    public Disaster(){
        getDisaster();
    }

    @Override
    protected void getDisaster() {
        Random random = new Random();
        int randomindex = random.nextInt(Disasters.length);
        this.name = Disasters[randomindex];
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Disaster disaster = (Disaster) obj;
        return name == disaster.name;
    }


    @Override
    public int hashCode() {
        return java.util.Objects.hash(name);
    }

    @Override
    public String toString() {
        return String.format("Disaster{name='%s'}",
                this.name);
    }

    @Override
    public void getNameVoice() {
    }

    @Override
    protected void getType() {
    }

    @Override
    protected void getName() {

    }
}
