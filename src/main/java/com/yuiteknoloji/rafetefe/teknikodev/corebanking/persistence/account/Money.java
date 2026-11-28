package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.account;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Money {
    /*
        Virgülden sonra 3 veya daha fazla basamaklı BigDecimal databasee yazılınca,
        dönen sonuç virgülden sonra 2 basamaklı oluyor.

        Eşitlik işlemleri ve testlerde yanlışlık yarattığı gibi, yuvarlama işlemlerini database'e teslim etmiş oluyoruz.

        Database'e yazılan tüm paralar, bu sınıfın içindeki validasyonlara maruz olmalı. Yanlışlıkla herhangi bir cebirsel işlem sonrası oluşan
        BigDecimal kontrol edilmeden database'e yazılmamalı.

        Utiller burada oluşturulabilir.
     */
    private BigDecimal amount;

    public Money(BigDecimal x){
        amount= x.setScale(2, RoundingMode.DOWN);
    }

    public static Money of(BigDecimal x){
        return new Money(x);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return Objects.equals(amount, money.amount);
    }

    public boolean equals(BigDecimal o) {
        if (o == null) return false;
        Money money = new Money(o);
        return this.equals(money);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(amount);
    }

    public BigDecimal bigDecimalValue(){
        return amount;
    }
}
