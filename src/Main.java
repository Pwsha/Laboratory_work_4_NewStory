import Object.*;

public class Main{
    public static void main(String[] args) {
        Hero hero = new Hero();
        Alive_sub traveler1 = new Alive_sub();
        Alive_sub traveler2 = new Alive_sub();
        World world = new World();
//        world.permCalm();
        world.getCalm();
        System.out.println(" ");
//        // cтрока 1
        hero.wakeUp("в неизвестном мире. ");
        hero.forget("всё, что с ним было до этого");
        System.out.print(". ");
        world.getnewCalm();
        System.out.println(" ");
        // строка 2
        hero.walk("вперёд и ");
        hero.meet(hero, traveler1, "обитателя этого мира");
        System.out.print(". ");
        world.getnewCalm();
        System.out.println(" ");
        // строка 3
        hero.talk(hero, traveler1, "решил");
        System.out.print(" ");
        traveler1.afraid(traveler1, hero,"неожиданно");
        System.out.print(". ");
        world.minusCalm();
        System.out.println(" ");
        //строка 4
        hero.goOut(hero, traveler1,"в итоге");
        System.out.print(". ");
        hero.wait("чего-то");
        System.out.print(". ");
        world.getnewCalm();
        System.out.println(" ");
        //строка 5
        traveler2.walk("к нему");
        System.out.print(". ");
        traveler2.help(traveler2, hero, ", сидевшего на полу");
        System.out.print(". ");
        world.getnewCalm();
        System.out.println(" ");
        world.showCalm();
        System.out.println(" ");
        //концовки
        if (hero.ending(hero)){
            //концовка 1
            //строка 6
            hero.build(hero,traveler2,"вместе с ");
            System.out.print(" и ");
            hero.friends(hero, traveler1," с радостью");
            System.out.println(".");
            // строка 7
            hero.stay(hero,traveler2,"в этом мире");
            //строка 8: доработать
        } else {
            //концовка 2
            //строка 6
            hero.notHelp("решил");
            hero.notReturn(hero, traveler2, "и больше");
            System.out.println(".");
            //строка 7
            hero.goAway("прочь");
            System.out.println(".");
            //строка 8
            hero.wakeUp("и ");
            hero.think(", что это был сон.");
        }
    }
}