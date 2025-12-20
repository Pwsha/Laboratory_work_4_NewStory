import Enums.Ending;
import Exceptions.DoNotWrongTextException;
import Object.*;

public class Main{
    public static void main(String[] args) throws DoNotWrongTextException {
        Hero hero = new Hero();
        Alive_sub traveler1 = new Alive_sub();
        Alive_sub traveler2 = new Alive_sub();
        World world = new World();
        BackstageVoice voice = new BackstageVoice();
        world.getCalm();
        System.out.println();
        // cтрока 1
        hero.wakeUp("в неизвестном мире ");
        world.showName();
        hero.getMessage(".");
        hero.forget("всё, что с ним было до этого");
        hero.getMessage(". |");
        world.getnewCalm();
        System.out.println();
        // строка 2
        hero.walk("вперёд");
        hero.getMessage(" и");
        hero.meet(hero, traveler1, ", обитателя этого мира");
        hero.getMessage(". |");
        world.getnewCalm();
        System.out.println(" ");
        // строка 3
        hero.talk(hero, traveler1, "решил");
        hero.getMessage(".");
        traveler1.afraid(traveler1, hero,"неожиданно");
        hero.getMessage(". |");
        world.minusCalm();
        System.out.println();
        //строка 4
        hero.goOut(hero, traveler1,"в итоге");
        hero.getMessage(".");
        hero.wait("чего-то");
        hero.getMessage(". |");
        world.getnewCalm();
        System.out.println();
        //строка 5
        traveler2.walk("к нему");
        hero.getMessage(".");
        traveler2.help(traveler2, hero, ", сидевшего на полу");
        hero.getMessage(". |");
        world.getnewCalm();
        System.out.println();
        //доп показатель
        world.showCalm();
        System.out.println();
        //концовки
        if (hero.endingHero(hero)){
            //концовка 1
            //строка 6
            hero.build(hero,traveler2,"вместе с");
            hero.getMessage(".");
            hero.friends(hero, traveler1," с радостью");
            hero.getMessage(".");
            System.out.println();
            // строка 7
            hero.stay("в этом мире ");
            world.showName();
            hero.getMessage(" навсегда.");
            System.out.println();
            //конец:
            voice.whisper("Но всё ли так хорошо?");
            System.out.println();
            voice.getEnding(Ending.HalfGood);
        } else {
            //концовка 2
            //строка 6
            hero.notHelp("решил");
            hero.getMessage("и");
            hero.notReturn(traveler2, "больше");
            hero.getMessage(".");
            System.out.println();
            //строка 7
            hero.goAway("прочь");
            hero.getMessage(".");
            System.out.println();
            //строка 8
            hero.wakeUp("с потом на лице");
            hero.getMessage(".");
            hero.think(", что это был лишь сон");
            hero.getMessage(".");
            System.out.println();
            //конец
            voice.whisper("Вот так закончилась история, но точно ли это сон?");
            System.out.println();
            voice.getEnding(Ending.HalfBad);
        }
    }
}