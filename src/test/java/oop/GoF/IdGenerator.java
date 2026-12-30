package oop.GoF;

import java.util.concurrent.atomic.AtomicInteger;

//signelton example
public final class IdGenerator {
    private static final IdGenerator INSTANCE = new IdGenerator();
    private final AtomicInteger genNext = new AtomicInteger(1);
    private IdGenerator(){}
    public int nextId(){
        return genNext.getAndIncrement();
    }

    public static IdGenerator getINSTANCE() {
        return INSTANCE;
    }
}





















