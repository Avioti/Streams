package com.pluralsight.streams;

public class Person {
    private String firstName,Lastname;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        Lastname = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastname() {
        return Lastname;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", Lastname='" + Lastname + '\'' +
                ", age=" + age +
                '}';
    }
}
