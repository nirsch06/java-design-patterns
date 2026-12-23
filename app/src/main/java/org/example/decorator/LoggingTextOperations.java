package org.example.decorator;

import org.example.logging.OperationLogger;
import org.example.text.TextOperations;

/**
 * <b>Decorator</b> pattern.
 *
 * <p>Wraps any {@link TextOperations} implementation and logs every call to the
 * shared {@link OperationLogger} (Singleton) before returning the delegate's
 * result unchanged.
 *
 * <p><b>Problem it solves:</b> adds auditing to text operations without
 * modifying {@code BasicTextOperations}, honoring the Open/Closed Principle.
 */
public class LoggingTextOperations implements TextOperations {

    /** The wrapped text service the calls are forwarded to. */
    private final TextOperations delegate;

    /** The shared audit log (Singleton). */
    private final OperationLogger logger = OperationLogger.getInstance();

    /**
     * Wraps the given text service with logging behavior.
     *
     * @param delegate the text implementation to decorate
     */
    public LoggingTextOperations(TextOperations delegate) {
        this.delegate = delegate;
    }

    @Override
    public String reverse(String s) {
        String result = delegate.reverse(s);
        logger.log("TEXT  reverse(\"" + s + "\") = \"" + result + "\"");
        return result;
    }

    @Override
    public boolean isPalindrome(String s) {
        boolean result = delegate.isPalindrome(s);
        logger.log("TEXT  isPalindrome(\"" + s + "\") = " + result);
        return result;
    }

    @Override
    public boolean isAnagram(String s1, String s2) {
        boolean result = delegate.isAnagram(s1, s2);
        logger.log("TEXT  isAnagram(\"" + s1 + "\", \"" + s2 + "\") = " + result);
        return result;
    }
}
