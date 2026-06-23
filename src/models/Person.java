package models;

import trees.BinaryTree;

public class Person implements Comparable<Person> {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

    // NECESARIO para el BinaryTree
    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name); // orden por nombre
    }

    public static void runPersonTree() {

        BinaryTree<Person> personTree = new BinaryTree<>();

        personTree.insert(new Person("Alice", 30));
        personTree.insert(new Person("Bob", 25));
        personTree.insert(new Person("Diego", 35));
        personTree.insert(new Person("Rafael", 28));

        System.out.println("Pre Order:");
        personTree.preOrder();

        System.out.println("In Order:");
        personTree.inOrder();

        System.out.println("Post Order:");
        personTree.posOrder();
    }
}