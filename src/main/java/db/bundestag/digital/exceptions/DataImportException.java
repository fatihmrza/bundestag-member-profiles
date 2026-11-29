package db.bundestag.digital.exceptions;

/**
 * Indicates that data could not be imported.
 * @author Fatih Mirza
 */
public class DataImportException extends Exception{
    public DataImportException(String message, Exception cause){
        super(message, cause);
    }
}
