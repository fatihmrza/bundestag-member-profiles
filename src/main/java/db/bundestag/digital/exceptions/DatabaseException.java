package db.bundestag.digital.exceptions;

/**
 *  Indicates that the database configuration could not be read.
 *  @author Fatih Mirza
 */
public class DatabaseException extends Exception {
    public DatabaseException(String message, Exception cause){
        super(message, cause);
    }
}
