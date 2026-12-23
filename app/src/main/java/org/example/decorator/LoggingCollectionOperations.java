package org.example.decorator;

import java.util.List;
import java.util.Map;

import org.example.collections.CollectionOperations;
import org.example.logging.OperationLogger;

/**
 * <b>Decorator</b> pattern.
 *
 * <p>Wraps any {@link CollectionOperations} implementation and logs every call
 * to the shared {@link OperationLogger} (Singleton) before returning the
 * delegate's result unchanged.
 *
 * <p><b>Problem it solves:</b> adds auditing to collection operations without
 * modifying {@code BasicCollectionOperations}, honoring the Open/Closed
 * Principle.
 */
public class LoggingCollectionOperations implements CollectionOperations {

    /** The wrapped collection service the calls are forwarded to. */
    private final CollectionOperations delegate;

    /** The shared audit log (Singleton). */
    private final OperationLogger logger = OperationLogger.getInstance();

    /**
     * Wraps the given collection service with logging behavior.
     *
     * @param delegate the collection implementation to decorate
     */
    public LoggingCollectionOperations(CollectionOperations delegate) {
        this.delegate = delegate;
    }

    @Override
    public Map<Character, Integer> charFrequency(String input) {
        Map<Character, Integer> result = delegate.charFrequency(input);
        logger.log("COLL  charFrequency(\"" + input + "\") = " + result);
        return result;
    }

    @Override
    public List<Integer> filterEvens(List<Integer> list) {
        List<Integer> result = delegate.filterEvens(list);
        logger.log("COLL  filterEvens(" + list + ") = " + result);
        return result;
    }

    @Override
    public String mostCommonWord(String text) {
        String result = delegate.mostCommonWord(text);
        logger.log("COLL  mostCommonWord(...) = \"" + result + "\"");
        return result;
    }
}
