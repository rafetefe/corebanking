package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions.InvalidArgumentException;

import java.util.Objects;

public class TcKimlik {

    private final String tc;

    public TcKimlik(String tcAsTxt){
        if(tcAsTxt.chars().allMatch(Character::isDigit) && tcAsTxt.length() == 11){
            tc = tcAsTxt;
        }else{
            tc=null;
            throw new InvalidArgumentException("Geçersiz TC");
        }
    }

    public static TcKimlik of(String tcAsTxt){
        return new TcKimlik(tcAsTxt);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TcKimlik tcKimlik = (TcKimlik) o;
        return Objects.equals(tc, tcKimlik.tc);
    }

    public boolean equals(String o) {
        if (o == null || o.isEmpty()) return false;
        TcKimlik tcKimlik = new TcKimlik(o);
        return tc.equals(tcKimlik.tc);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tc);
    }

    @Override
    public String toString() {
        return tc;
    }
}
