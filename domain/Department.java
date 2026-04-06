<<<<<<< HEAD
package edu.ccrm.domain;
=======
package domain;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

public enum Department {
    COMPUTER_SCIENCE("CS", "Computer Science"),
    ELECTRICAL_ENGINEERING("EE", "Electrical Engineering"),
    MECHANICAL_ENGINEERING("ME", "Mechanical Engineering"),
    MATHEMATICS("MATH", "Mathematics"),
    PHYSICS("PHY", "Physics");
    
    private final String code;
    private final String fullName;
    
    Department(String code, String fullName) {
        this.code = code;
        this.fullName = fullName;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    @Override
    public String toString() {
        return fullName;
    }
}