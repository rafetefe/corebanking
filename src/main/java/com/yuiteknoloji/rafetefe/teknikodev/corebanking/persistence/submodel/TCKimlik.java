package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.submodel;

import java.util.Objects;

public class TCKimlik {
    //TODO: Converter for Basic Persistence Model

    private String tc;

    TCKimlik(){
    }

    TCKimlik(String tcAsTxt){
        if(tcAsTxt.chars().allMatch(Character::isDigit) && tcAsTxt.length() == 11){
            tc = tcAsTxt;
        }else{
            throw new RuntimeException("Geçersiz TC");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TCKimlik tcKimlik = (TCKimlik) o;
        return Objects.equals(tc, tcKimlik.tc);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(tc);
    }

    @Override
    public String toString() {
        return "TCKimlik{" +
                "tc='" + tc + '\'' +
                '}';
    }
}
