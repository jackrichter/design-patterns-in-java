package com.activemesa.solid.dip.example1;

import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.List;

/// # ***DIP - Dependency Inversion Principle (Example 1)***
/// ***A. High-level modules should not depend on low-level modules.***\
/// ***B. Both should depend on abstractions.***
enum Relationship {
    PARENT,
    CHILD,
    SIBLING
}

public class Person {

    public String name;
    // dob etc.

    public Person(String name) {
        this.name = name;
    }
}

/// ***With this Interface, we can decouple the high-level module from the low-level module***
interface RelationshipBrowser {

    List<Person> findAllChildrenOf(String name);
}

/// ***The main Low-Level class***
class Relationships implements RelationshipBrowser {

    // Using Triplet - requires javatuples library (jar)
    private List<Triplet<Person, Relationship, Person>> relations = new ArrayList<>();

    @Override
    public List<Person> findAllChildrenOf(String name) {
        return relations.stream()
                .filter(triplet -> triplet.getValue0().name.equals(name)
                && triplet.getValue1() == Relationship.PARENT)
                .map(Triplet::getValue2)
                .toList();
    }

    public void addParentAndChild(Person parent, Person child) {
        relations.add(new Triplet<>(parent, Relationship.PARENT, child));
        relations.add(new Triplet<>(child, Relationship.CHILD, parent));
    }

    // Not needed in the correct solution
//    public List<Triplet<Person, Relationship, Person>> getRelations() {
//        return relations;
//    }
}

/// ***The High-Level class***
class Research {

    // Tightly coupled dependency (not desired)
//    public Research(Relationships relationships) {
//        List<Triplet<Person, Relationship, Person>> relations = relationships.getRelations();
//        relations.stream()
//                .filter(x -> x.getValue0().name.equals("John")
//                        && x.getValue1() == Relationship.PARENT)
//                .forEach(ch -> System.out.println("John has a child called " + ch.getValue2().name));
//    }

    /// ***With Dependency Inversion Principle***
    public Research(RelationshipBrowser browser) {
        List<Person> children = browser.findAllChildrenOf("John");
        children.forEach(child -> System.out.println("John has a child called " + child.name));
    }
}

class DIPDemo {

    static void main(String[] args) {
        Person parent = new Person("John");
        Person child1 = new Person("Chris");
        Person child2 = new Person("Matt");

        // low-level module
        Relationships relationships = new Relationships();
        relationships.addParentAndChild(parent, child1);
        relationships.addParentAndChild(parent, child2);

        // run business
        new Research(relationships);
    }
}

