package com.smartnexus.dao;

/**
 * Custom exception for DAO layer operations.
 * Wraps SQLException and provides context for data access failures.
 */
public class DAOException extends Exception {
    
    /**
     * Constructs a new DAOException with the specified detail message.
     * @param message the detail message
     */
    public DAOException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new DAOException with the specified detail message and cause.
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public DAOException(String message, Throwable cause) {
        super(message, cause);
    }
    
    /**
     * Constructs a new DAOException with the specified cause.
     * @param cause the cause of the exception
     */
    public DAOException(Throwable cause) {
        super(cause);
    }
}
