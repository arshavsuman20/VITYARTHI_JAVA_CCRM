<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

public enum Semester {
    SPRING("Spring"), 
    SUMMER("Summer"), 
    FALL("Fall"), 
    WINTER("Winter");
    
    private final String displayName;
    
    Semester(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}