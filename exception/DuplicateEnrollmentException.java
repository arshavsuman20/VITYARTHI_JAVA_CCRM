<<<<<<< HEAD
package edu.ccrm.exception;
=======
package exception;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

public class DuplicateEnrollmentException extends Exception {
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
    
    public DuplicateEnrollmentException(String message, Throwable cause) {
        super(message, cause);
    }
}