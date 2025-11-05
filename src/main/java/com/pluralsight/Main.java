package com.pluralsight;

import com.pluralsight.streams.Person;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Person> people = new ArrayList<>();
    private static final List<Person> matchedPeople = new ArrayList<>();
    private static boolean running = true;

    public static void main(String[] args) {

        people.add(new Person("John", "Doe", 30));
        people.add(new Person("Jane", "Smith", 25));
        people.add(new Person("Mike", "Johnson", 40));
        people.add(new Person("Emily", "Davis", 35));
        people.add(new Person("David", "Wilson", 28));
        people.add(new Person("Sarah", "Brown", 32));
        people.add(new Person("Chris", "Jones", 45));
        people.add(new Person("Anna", "Garcia", 22));
        people.add(new Person("James", "Martinez", 38));
        people.add(new Person("Laura", "Rodriguez", 27));

         while(running){
            menu();
            menuChoice();
        }


    }

    private static void stopRunning() {
        running = false;
    }

    private static void menu() {
        System.out.println();
        System.out.println("1 - Search");
        System.out.println("2 - Search History");
        System.out.println("3 - Display Average Age");
        System.out.println("4 - Display Oldest");
        System.out.println("5 - Display Youngest");
        System.out.println("3 - Exit");
        System.out.println();

    }

    private static void menuChoice() {
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch (choice) {
            case 1 -> {
                String name = prompt();
                addPeople(name);
            }
            case 2 -> matchedPeople();
            case 3 -> {
                System.out.println();
                System.out.println(averageAge());

            }
            case 4 -> {
                System.out.println();
                System.out.println(displayEldest(people));
            }
            case 5 -> {
                System.out.println();
                System.out.println(displayYoungest(people));

            }
            case 6 -> stopRunning();
            default -> System.out.println("Invalid Choice");
        }
    }

    private static String prompt() {
        System.out.println("Enter a First or Last Name to Search: ");
        return scanner.nextLine().trim();

    }

    private static void addPeople(String choice) {
        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(choice) || person.getLastname().equalsIgnoreCase(choice)) {
                matchedPeople.add(person);
                System.out.println("Added: " + person.getFirstName() + " " + person.getLastname() + ", Age: " + person.getAge() + " Too Search History");
            }

        }
    }

    private static void matchedPeople() {
        System.out.println("Search History:");
        for (Person person : matchedPeople) {
            System.out.println(person.getFirstName() + " " + person.getLastname() + ", Age: " + person.getAge());
        }

    }

    private static int averageAge(){
        int totalAge = 0;
        for(Person person : people){
            totalAge += person.getAge();
        }
        return totalAge / people.size();
    }

    private static Person displayEldest(List<Person> people){
        Person eldest = people.get(0);
        for(Person person : people){
            if(person.getAge() > eldest.getAge()){
                eldest = person;
            }

        }
        return eldest;
    }

    private static Person displayYoungest(List<Person> people){
        Person eldest = people.get(0);
        for(Person person : people){
            if(person.getAge() < eldest.getAge()){
                eldest = person;
            }

        }
        return eldest;
    }

}
