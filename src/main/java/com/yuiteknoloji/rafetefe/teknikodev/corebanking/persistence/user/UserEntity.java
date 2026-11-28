package com.yuiteknoloji.rafetefe.teknikodev.corebanking.persistence.user;

import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.PhoneNumber;
import com.yuiteknoloji.rafetefe.teknikodev.corebanking.api.service.user.TcKimlik;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

@Table(name="users")
public class UserEntity {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @Version
    private int version;

    private String firstName;
    private String lastName;
    private String tcKimlik;
    private String password;
    private String phoneNumber;
    private Instant creationDate;

    public UserEntity(){
    }

    public UserEntity(String firstName,
                      String lastName,
                      TcKimlik tcKimlik,
                      Instant creationDate,
                      String password,
                      PhoneNumber phoneNumber) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.tcKimlik = tcKimlik.toString();
        this.password = password;
        this.phoneNumber = phoneNumber.toString();
        this.creationDate = creationDate.truncatedTo(ChronoUnit.MILLIS);
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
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

    public TcKimlik getTcKimlik() {
        return TcKimlik.of(tcKimlik);
    }

    public void setTcKimlik(TcKimlik tcKimlik) {
        this.tcKimlik = tcKimlik.toString();
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate.truncatedTo(ChronoUnit.MILLIS);;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserEntity that = (UserEntity) o;
        return version == that.version && Objects.equals(id, that.id) && Objects.equals(firstName, that.firstName) && Objects.equals(lastName, that.lastName) && Objects.equals(tcKimlik, that.tcKimlik) && Objects.equals(creationDate, that.creationDate) && Objects.equals(password, that.password) && Objects.equals(phoneNumber, that.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, version, firstName, lastName, tcKimlik, creationDate, password, phoneNumber);
    }

    @Override
    public String toString() {
        return "UserEntity{" +
                "id=" + id +
                ", version=" + version +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", tcKimlik='" + tcKimlik + '\'' +
                ", creationDate=" + creationDate +
                ", password='" + password + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
