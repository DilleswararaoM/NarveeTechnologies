package Utils;

public class DataMismatchException extends RuntimeException {
    public DataMismatchException(String actual, String expected) {
        super("Validation Failed! Found: [" + actual + "] but expected: [" + expected + "]");
    }
}
