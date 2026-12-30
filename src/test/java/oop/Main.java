package oop;

import oop.GoF.IdGenerator;
import oop.GoF.SingletonINstance;
import oop.GoF.SingletonPractice2;

import java.math.BigDecimal;

public class Main {
    public static void main(String... args){
        Money m = new Money(BigDecimal.valueOf(123.11), Currency.of("USD"));
        Money m2 = new Money(BigDecimal.valueOf(123.11), Currency.of("USD"));
        System.out.println(m.equals(m2));

        //check singleton

        IdGenerator gen1 = IdGenerator.getINSTANCE();
        System.out.println(gen1.nextId());
        System.out.println(gen1.nextId());
        IdGenerator gen2 = IdGenerator.getINSTANCE();
        System.out.println(gen2.nextId());
        System.out.println(gen1.equals(gen2));

        System.out.println(SingletonINstance.getInstance().getNext());
        System.out.println(SingletonINstance.getInstance().getNext());

        System.out.println(SingletonPractice2.getInstance().equals(SingletonPractice2.getInstance()));

    }
}
