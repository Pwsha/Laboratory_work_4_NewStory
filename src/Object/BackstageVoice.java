package Object;

import Enums.Ending;
import Interface.AliveNames;
import Object.Abstract.Object;

import java.util.Random;

public final class BackstageVoice extends Object implements AliveNames {

    public BackstageVoice(){
        getNameVoice();
    }

    @Override
    public void getNameVoice() {
        Random random = new Random();
        int randomindex = random.nextInt(NamesVoice.length);
        this.name = NamesVoice[randomindex];
    }

    public void getEnding(Ending end){
        switch (end){
            case Bad -> System.out.print(this.name + ": Получена концовка 1/4");
            case HalfBad -> System.out.print(this.name + ": Получена концовка 2/4");
            case HalfGood -> System.out.print(this.name + ": Получена концовка 3/4");
            case Good -> System.out.print(this.name + ": Получена концовка 4/4");
        }
    }

    public void whisper(String text){
        System.out.print(this.name + ": " + text);
    }

    @Override
    public boolean equals(java.lang.Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BackstageVoice voice = (BackstageVoice) obj;
        return name == voice.name;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name);
    }

    @Override
    public String toString() {
        return String.format("Voice{name='%s'}",
                name);
    }

    @Override
    protected void getType() {
    }

    @Override
    protected void getName() {
    }

    @Override
    protected void getDisaster() {
    }
}
