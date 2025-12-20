package Exceptions;

public class DoNotWrongTextException extends Exception {
    public DoNotWrongTextException() {
        System.err.println("НЕ ЗАБЫВАЙТЕ ТЕКСТ!!!");
    }
}
