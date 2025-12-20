import Enums.Ending;
import Exceptions.DoNotWrongTextException;
import Object.*;

public class Main{
    public static void main(String[] args) throws DoNotWrongTextException {
        // Живые объекты
        Hero hero = new Hero();
        Alive_sub traveler1 = new Alive_sub();
        Alive_sub traveler2 = new Alive_sub();
        BackstageVoice voice = new BackstageVoice();
        Disaster disaster = new Disaster();
        // Не живой объект - мир
        World world = new World();
        // Вступление
        voice.whisper("Это история про мальчика, который попал в неизвестное место.");
        System.out.println();
        world.getCalm();
        System.out.println();
        // Строка 1
        hero.wakeUp("в неизвестном мире ");
        world.showName();
        voice.getMessage(".");
        hero.forget("всё, что с ним было до этого");
        voice.getMessage(". |");
        world.getNewCalm();
        System.out.println();
        // строка 2
        hero.walk("вперёд");
        voice.getMessage(" и");
        hero.meet(hero, traveler1, ", обитателя этого мира");
        voice.getMessage(". |");
        world.getNewCalm();
        System.out.println(" ");
        // строка 3
        hero.talk(hero, traveler1, "решил");
        voice.getMessage(".");
        traveler1.afraid(traveler1, hero, "неожиданно");
        voice.getMessage(". |");
        world.minusCalm();
        System.out.println();
        //строка 4
        hero.goOut(hero, traveler1, "в итоге");
        voice.getMessage(".");
        hero.wait("чего-то");
        voice.getMessage(". |");
        world.getNewCalm();
        System.out.println();
        //строка 5
        traveler2.walk("к нему");
        voice.getMessage(".");
        traveler2.help(traveler2, hero, ", сидевшего на полу");
        voice.getMessage(". |");
        world.getNewCalm();
        System.out.println();
        //доп показатель
        world.showCalm();
        System.out.println();
        //концовки
        if (world.endingWorld(world) == 1) {
            //концовка 1
            //строка 6
            hero.notHelp("решил");
            voice.getMessage("и");
            hero.notReturn(traveler2, "больше");
            voice.getMessage(". |");
            world.worldAgony();
            System.out.println();
            //строка 7
            hero.goAway("прочь");
            voice.getMessage(". Но");
            disaster.begin("вдруг");
            voice.getMessage(". |");
            world.broke();
            System.out.println();
            //строка 8
            disaster.hit(disaster, hero, "внезапно");
            voice.getMessage(".");
            hero.notFree("навсегда");
            voice.getMessage(".");
            System.out.println();
            //конец
            voice.whisper("Ужасный конец. Но нельзя ли было получить лучше?");
            System.out.println();
            voice.getEnding(Ending.Bad);
        } else if ((!hero.endingHero(hero) & world.endingWorld(world) == 0)) {
            //концовка 2
            //строка 6
            hero.notHelp("решил");
            voice.getMessage("и");
            hero.notReturn(traveler2, "больше");
            voice.getMessage(". |");
            world.worldAgony();
            System.out.println();
            //строка 7
            hero.goAway("прочь");
            voice.getMessage(". Но");
            disaster.begin("вдруг");
            voice.getMessage(".");
            System.out.println();
            //строка 8
            hero.wakeUp("с потом на лице");
            voice.getMessage(".");
            hero.think(", что это был лишь сон");
            voice.getMessage(".");
            System.out.println();
            //конец
            voice.whisper("Вот так закончилась история, но точно ли это сон?");
            System.out.println();
            voice.getEnding(Ending.HalfBad);
        } else if (hero.endingHero(hero) & world.endingWorld(world) == 0) {
            //концовка 3
            //строка 6
            hero.build(hero, traveler2, "вместе с");
            voice.getMessage(".");
            hero.friends(hero, traveler1, " с радостью");
            voice.getMessage(". |");
            world.happy();
            System.out.println();
            // строка 7
            hero.stay("в этом мире ");
            world.showName();
            voice.getMessage(" навсегда.");
            System.out.println();
            // конец
            voice.whisper("Но всё ли так хорошо?");
            System.out.println();
            voice.getEnding(Ending.HalfGood);
        } else if (world.endingWorld(world) == 2) {
            //концовка 4
            //строка 6
            hero.build(hero, traveler2, "вместе с");
            voice.getMessage(".");
            hero.friends(hero, traveler1, " с радостью");
            voice.getMessage(". |");
            world.happy();
            System.out.println();
            // строка 7
            hero.think(", что это сон");
            voice.getMessage(". Но теперь");
            hero.canReturn(hero, traveler1, traveler2, "каждую ночь");
            voice.getMessage(".");
            System.out.println();
            // конец
            voice.whisper("Вот теперь и вправду всё хорошо!");
            System.out.println();
            voice.getEnding(Ending.Good);
        }
//        System.out.println();
//        // Демонстрация работы исключения
//        System.out.println("\n=== Демонстрация обработки исключения ===");
//        try {
//            voice.getMessage(" ");
//        } catch (DoNotWrongTextException err) {
//            System.out.println("Обработано исключение: " + err.getMessage());
//            System.out.println("Попытка ничего не написать исключена.");
//        }
    }
}