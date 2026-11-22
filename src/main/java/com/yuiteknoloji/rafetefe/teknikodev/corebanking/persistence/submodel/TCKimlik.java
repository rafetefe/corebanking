package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel;

import java.util.Objects;

public class TCKimlik {

    private final String tc;

    public TCKimlik(String tcAsTxt){
        if(tcAsTxt.chars().allMatch(Character::isDigit) && tcAsTxt.length() == 11){
            tc = tcAsTxt;
        }else{
            tc=null;
            throw new RuntimeException("Geçersiz TC");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TCKimlik tcKimlik = (TCKimlik) o;
        return Objects.equals(tc, tcKimlik.tc);
    }

    public boolean equals(String o) {
        if (o == null || o.isEmpty()) return false;
        TCKimlik tcKimlik = new TCKimlik(o);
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
