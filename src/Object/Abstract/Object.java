package Object.Abstract;

import Enums.Property;
import Exceptions.DoNotWrongTextException;


public abstract class Object {
    public String name;
    public Property property;
    public String message = "";

    // Общая история
    public void meet(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " с презрением встретил " + o2.name + text);
            case "Normal" -> System.out.print(o1.name + " встретил " + o2.name + text);
            case "Happy" -> System.out.print(o1.name + " с улыбкой встретил " + o2.name + text);
        }
    }

    public void wakeUp(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " возмущённо просыпается и встаёт на ноги " + text);
            case "Normal" -> System.out.print(this.name + " просыпается и встаёт на ноги " + text);
            case "Happy" -> System.out.print(this.name + " счастливый просыпается и встаёт на ноги " + text);
        }
    }

    public void forget(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " беситься, что забыл " + text);
            case "Normal" -> System.out.print(this.name + " забыл " + text);
            case "Happy" -> System.out.print(this.name + " удивлён, что забыл " + text);
        }
    }

    public void walk(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " с гневом пошёл " + text);
            case "Normal" -> System.out.print(this.name + " пошёл " + text);
            case "Happy" -> System.out.print(this.name + " в припрыжку пошёл " + text);
        }
    }

    public void talk(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " наорать на " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " поговорить с " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " поприветствовать " + o2.name);
        }
    }

    public void afraid(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " испугался от " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " сильно испугался от " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " испугался и убежал от " + o2.name);
        }
    }

    public void goOut(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " " + text + " плюнул и расстался с " + o2.name);
            case "Normal" -> System.out.print(o1.name + " " + text + " расстался с " + o2.name);
            case "Happy" -> System.out.print(o1.name + " " + text + " погрустил и расстался с " + o2.name);
        }
    }

    public void wait(String text){
        switch (property.getPROP()) {
            case "Ugli" -> System.out.print(this.name + " со скукой ждёт " + text);
            case "Normal" -> System.out.print(this.name + " ждёт " + text);
            case "Happy" -> System.out.print(this.name + " неохотно ждёт " + text);
        }
    }

    public void help(Object o1, Object o2, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " нехотя попросил помочь " + o2.name + text);
            case "Normal" -> System.out.print(o1.name + " попросил помочь " + o2.name + text);
            case "Happy" -> System.out.print(o1.name + " оживился и попросил помочь " + o2.name + text);
        }
    }


    // вариант 3
    public void notHelp(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " " + text + " злостно не помогать ");
            case "Normal" -> System.out.print(this.name + " " + text +" не помогать ");
        }
    }

    public void notReturn(Object o1, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(text + " никогда не возвращаться к " + o1.name);
            case "Normal" -> System.out.print(text +" не возвращаться к " + o1.name);
        }
    }

    public void goAway(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " быстро убегает " + text);
            case "Normal" -> System.out.print(this.name + " бежит " + text);
        }
    }

    public void think(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " внезапно понял" + text);
            case "Normal" -> System.out.print(this.name + " понял" + text);
            case "Happy" -> System.out.print(this.name + " радостно понял" + text);
        }
    }

    //вариант 2
    public void build(Object o1, Object o2, String text){
        System.out.print(o1.name + " строит дом " + text + " " + o2.name);
    }

    public void friends(Object o1, Object o2, String text){
        System.out.print(o1.name + text + " подружился с " + o2.name);
    }

    public void stay(String text){
        System.out.print(this.name + " остаётся " + text);
    }

    // вариант 1
    public void notFree(String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(this.name + " справедливо заключён в тюрьме " + text);
            case "Normal" -> System.out.print(this.name + " заключён в тюрьме " + text);
            case "Happy" -> System.out.print(this.name + " не справедливо заключён в тюрьме " + text);
        }
    }

    // вариант 4
    public void canReturn(Object o1, Object o2, Object o3, String text){
        switch (property.getPROP()){
            case "Ugli" -> System.out.print(o1.name + " не заслуженно может возвращаться к " + o2.name +" и " + o3.name + " " + text);
            case "Normal" -> System.out.print(o1.name + " может возвращаться к " + o2.name +" и " + o3.name + " " + text);
            case "Happy" -> System.out.print(o1.name + " заслуженно может возвращаться к " + o2.name +" и " + o3.name + " " + text);
        }
    }

    // Общее
    public void begin(String text){
        System.out.print(text + " произошёл " + this.name);
    }

    public void hit(Object o1, Object o2,String text){
        System.out.print(o1.name + " " + text + " обрушивает землю под " + o2.name);
    }

    public boolean endingHero(Object o1){
        return o1.property == Property.Happy;
    }

    // Исключение
    public void getMessage(String note) throws DoNotWrongTextException {
        if(note == " "){
            throw new DoNotWrongTextException();
        }
        System.out.print(this.message + note + " ");
        this.message = "";
    }

    //Абстрактные методы
    protected abstract void getDisaster();

    public abstract void getNameVoice();

    protected abstract void getType();

    protected abstract void getName();
}
