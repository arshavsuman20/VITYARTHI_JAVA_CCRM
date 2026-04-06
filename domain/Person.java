<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

import java.time.LocalDate;
import java.util.Objects;

public abstract class Person {
    private final String id;
    private String fullName;
    private String email;
    private LocalDate dateCreated;
    
    public Person(String id, String fullName, String email) {
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.fullName = Objects.requireNonNull(fullName, "Full name cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.dateCreated = LocalDate.now();
    }
    
    // Getters and setters
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDateCreated() { return dateCreated; }
    
    @Override
    public String toString() {
        return "Person{id='" + id + "', fullName='" + fullName + "', email='" + email + "'}";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    // Abstract method to be implemented by subclasses
    public abstract String getRole();
}