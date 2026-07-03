// Checked exception — extends Exception, not RuntimeException.
// The compiler forces any caller to catch it or declare "throws".
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
