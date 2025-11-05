package com.pluralsight.streams;

import com.pluralsight.data.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class StreamsMain {
    private static final Scanner scanner = new Scanner(System.in);
    private static ArrayList<Person> people = new ArrayList<>();
    private static List<Person> matchedPeople = new ArrayList<>();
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

        while (running) {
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
        matchedPeople = people.stream()
                .filter(person -> person.getFirstName().equalsIgnoreCase(choice) || person.getLastname().equalsIgnoreCase(choice))
                .peek(person -> System.out.println("Added: " + person.getFirstName() + " " + person.getLastname() + ", Age: " + person.getAge() + " Too Search History"))
                .toList();

    }

    private static void matchedPeople() {
        matchedPeople.forEach(person -> System.out.println(person.getFirstName() + " " + person.getLastname() + ", Age: " + person.getAge()));

    }

    private static int averageAge() {
        return people.stream().map(person -> person.getAge() / people.size()).reduce(0, (a, b) -> a + b);
    }

    private static Person displayEldest(List<Person> people) {
        return people.stream().max(Comparator.comparingInt(Person::getAge)).orElseThrow();
    }

    private static Person displayYoungest(List<Person> object) {
        return object.stream().min((person1, person2) -> Integer.compare(person1.getAge(), person2.getAge())).orElseThrow();
    }

}
