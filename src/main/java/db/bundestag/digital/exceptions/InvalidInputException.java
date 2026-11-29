package db.bundestag.digital.exceptions;

/**
 * Indicates that a menu choice is invalid.
 * @author Fatih Mirza
 */
public class InvalidInputException extends java.lang.Exception {
    public InvalidInputException(String message){
        super(message);
    }

}
