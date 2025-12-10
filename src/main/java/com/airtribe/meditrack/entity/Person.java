package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

public abstract class Person {
    protected final String id;
    private String name;
    private int age;

    // Static initialization block - demonstrates static initialization
    private static final int MIN_AGE;
    private static final int MAX_AGE;

    static {
        // Initialize constants in static block
        MIN_AGE = 0;
        MAX_AGE = 150;
        System.out.println("[Person] Static block initialized: Age range " + MIN_AGE + "-" + MAX_AGE);
    }

    protected Person(String id, String name, int age) {
        if (!Validator.isNonEmpty(id) || !Validator.isNonEmpty(name)) {
            throw new InvalidDataException("id and name must be provided");
        }
        Validator.validateAge(age);
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!Validator.isNonEmpty(name))
            throw new InvalidDataException("name required");
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        Validator.validateAge(age);
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("%s[id=%s,name=%s,age=%d]", this.getClass().getSimpleName(), id, name, age);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
