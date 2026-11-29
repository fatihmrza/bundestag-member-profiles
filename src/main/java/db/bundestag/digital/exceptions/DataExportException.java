package db.bundestag.digital.exceptions;

/**
 * Indicates that data could not be exported.
 * @author Fatih Mirza
 */
public class DataExportException extends Exception{
    public DataExportException(String message, Exception cause){
        super(message, cause);

    }
}
