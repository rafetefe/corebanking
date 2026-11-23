package com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.dto;

public class User {
    private String firstName;
    private String lastName;
    private String tcKimlik;
    private String phoneNumber;

    public User(String firstName, String lastName, String tcKimlik, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.tcKimlik = tcKimlik;
        this.phoneNumber = phoneNumber;
    }

    public User() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getTcKimlik() {
        return tcKimlik;
    }

    public void setTcKimlik(String tcKimlik) {
        this.tcKimlik = tcKimlik;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
