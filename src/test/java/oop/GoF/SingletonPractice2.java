package oop.GoF;

public final class SingletonPractice2 {
    private SingletonPractice2(){}
    private static final SingletonPractice2 instance = new SingletonPractice2();
    public static SingletonPractice2 getInstance(){
        return instance;
    }
}
