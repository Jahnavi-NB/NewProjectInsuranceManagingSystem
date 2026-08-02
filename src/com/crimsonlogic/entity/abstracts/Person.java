package com.crimsonlogic.entity.abstracts;

import java.util.Objects;

public abstract class Person {

    private String personId;
    private String name;
    private String email;
    private String mobile;
    private String address;

    // Default Constructor
    public Person() {
    }

    // Parameterized Constructor
    public Person(String personId, String name, String email, String mobile, String address) {
        this.personId = personId;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
    }


    // Getters and Setters

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Abstract Method (Polymorphism)

    public abstract void displayDetails();


    @Override
    public String toString() {
        return "Person{" +
                "personId=" + personId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", address='" + address + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Person person = (Person) obj;

        return personId == person.personId;
    }

    // hashCode()

    @Override
    public int hashCode() {
        return Objects.hash(personId);
    }

}