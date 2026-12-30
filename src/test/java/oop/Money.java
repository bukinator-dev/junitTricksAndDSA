package oop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

// Напишите класс Money (сумма BigDecimal и валюта Currency),
// который нельзя изменить после создания и который корректно работает как ключ HashMap.
// Затем перепишите его как record с проверкой в конструкторе.
public final class Money {
    private final BigDecimal sum;
    private final Currency currency;
    public Money(BigDecimal sum, Currency currency){
        this.sum = Objects.requireNonNull(sum)
                .setScale(currency.getDefaultNonFractionalDigits(),
                        RoundingMode.DOWN);
        this.currency = Objects.requireNonNull( currency);
    }

    public Money plus(Money o){
        if(!currency.equals(o.currency)) throw new IllegalArgumentException("currency mismatch");
        return new Money(sum.add(o.sum),currency);
    }

    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof Money m)) return false;
        return sum.equals(m.sum) && currency.equals(m.currency);
    }
}


class Currency{
    private final String name;
    public Currency(String name){
        this.name = name;
    }

    public static Currency of(String usd) {
        return new Currency(usd);
    }

    public String getCurrencyName(){
        return name;
    }

    public int getDefaultNonFractionalDigits(){
        return 3;
    }
}