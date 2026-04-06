<<<<<<< HEAD
package edu.ccrm.exception;
=======
package exception;
>>>>>>> 9d571e3 (Updated project structure, fixed packages, working version)

public class MaxCreditLimitExceededException extends Exception {
    private final int currentCredits;
    private final int attemptedCredits;
    private final int maxAllowed;
    
    public MaxCreditLimitExceededException(String message, int currentCredits, int attemptedCredits, int maxAllowed) {
        super(message);
        this.currentCredits = currentCredits;
        this.attemptedCredits = attemptedCredits;
        this.maxAllowed = maxAllowed;
    }
    
    public int getCurrentCredits() {
        return currentCredits;
    }
    
    public int getAttemptedCredits() {
        return attemptedCredits;
    }
    
    public int getMaxAllowed() {
        return maxAllowed;
    }
}