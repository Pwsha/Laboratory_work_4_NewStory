package Object.Abstract;

import Enums.Ending;
import Enums.Property;

public abstract class Object {
    public String name;
    public Property property;
    public Ending end;
    public String flag;

    public void meet(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " с презрением встретил " + o2.name + " " + text);
            case "Normal" -> System.out.print(o1.name + " встретил " + o2.name + " " + text);
            case "Happy" -> System.out.print(o1.name + " с улыбкой встретил " + o2.name + " " + text);
        }
    }

    public void wakeUp(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " возмущённое просыпается и встаёт на ноги " + text);
            case "Normal" -> System.out.print(this.name + " просыпается и встаёт на ноги " + text);
            case "Happy" -> System.out.print(this.name + " счастливый просыпается и встаёт на ноги " + text);
        }
    }

    public void forget(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " беситься, что забыл " + text);
            case "Normal" -> System.out.print(this.name + " забыл " + " " + text);
            case "Happy" -> System.out.print(this.name + " удивлён, что забыл " + text);
        }
    }

    public void walk(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " с гневом пошёл " + text);
            case "Normal" -> System.out.print(this.name + " пошёл " + text);
            case "Happy" -> System.out.print(this.name + " в припрыжку пошёл " + text); //вперёд
        }
    }

    public void talk(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " наорать на " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " поговорить с " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " поприветствовать " + o2.name); // решил
        }
    }

    public void afraid(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " испугался от " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " сильно испугался от " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " испугался и убежал от " + o2.name); // неожиданно
        }
    }

    public void goOut(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " плюнул и расстался с " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " расстался с " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " погрустил и расстался " + o2.name); // В итоге
        }
    }

    public void wait(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " со скукой ждёт " + text);
            case "Normal" -> System.out.print(this.name + " ждёт " + text);
            case "Happy" -> System.out.print(this.name + " неохотно ждёт " + text); //чего-то
        }
    }

    public void help(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " нехотя попросил помочь " + o2.name + text);
            case "Normal" -> System.out.print(o1.name + " попросил помочь " + o2.name + text);
            case "Happy" -> System.out.print(o1.name + " оживился и попросил помочь " + o2.name + text); // Сидевшего на полу.
        }
    }

    // 1 вариант
    public void notHelp(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " " + text + " злостно не помогать ");
            case "Normal" -> System.out.print(this.name + " " + text +" не помогать ");// решил.
        }
    }

    public void notReturn(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " не возвращаться " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text +" не возвращаться " + o2.name);// и больше.
        }
    }

    public void goAway(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " быстро убегал" + " " + text);
            case "Normal" -> System.out.print(this.name + " бежал" + " " + text);
            case "Happy" -> System.out.print(this.name + " бежал" + " " + text);// прочь.
        }
    }

    public void think(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " понял" + text);
            case "Normal" -> System.out.print(this.name + " понял" + text);// что это был сон.
        }
    }

    //вариант 2
    public void build(Object o1, Object o2, String text){
        System.out.print(o1.name + " строит дом вместе с" + o2.name); // вместе с.
    }

    public void friends(Object o1, Object o2, String text){
        System.out.print(o1.name + text + " подружился с " + o2.name); // вместе с.
    }

    public void stay(Object o1, Object o2, String text){
        System.out.print(o1.name + " остаётся " + text + " " + o2.name); // в этом мире.
    }

    public boolean ending(Object o1){
        return o1.property == Property.Happy;
    }

    protected abstract void getType();

    protected abstract void getName();

}
