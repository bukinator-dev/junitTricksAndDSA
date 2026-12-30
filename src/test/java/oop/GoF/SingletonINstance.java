package oop.GoF;

import java.util.concurrent.atomic.AtomicInteger;

public class SingletonINstance{
    private static final SingletonINstance instance = new SingletonINstance();
    private SingletonINstance(){}
    public static SingletonINstance getInstance(){
        return instance;
    }

    private final AtomicInteger next = new AtomicInteger(1);
    public int getNext(){
        return next.getAndIncrement();
    }

}
