package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.exceptions.InvalidArgumentException;

import java.util.Objects;
import java.util.stream.IntStream;

public class PhoneNumber {
    //TODO implement validator or use google libphonenumber
    private final String phone;
    public PhoneNumber(String phoneAsTxt){
        this.phone = phoneAsTxt;
    }

    public static PhoneNumber of(String phoneAsTxt){
        return new PhoneNumber(phoneAsTxt);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PhoneNumber that = (PhoneNumber) o;
        return Objects.equals(phone, that.phone);
    }

    public boolean equals(String o) {
        if (o == null || o.isBlank()) return false;
        PhoneNumber that = new PhoneNumber(o);
        return Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(phone);
    }

    @Override
    public String toString() {
        return phone;
    }
}
