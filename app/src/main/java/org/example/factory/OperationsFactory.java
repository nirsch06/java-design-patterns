package org.example.factory;

import org.example.collections.BasicCollectionOperations;
import org.example.collections.CollectionOperations;
import org.example.core.Operations;
import org.example.decorator.CachingMathOperations;
import org.example.decorator.LoggingCollectionOperations;
import org.example.decorator.LoggingMathOperations;
import org.example.decorator.LoggingTextOperations;
import org.example.math.BasicMathOperations;
import org.example.math.MathOperations;
import org.example.text.BasicTextOperations;
import org.example.text.TextOperations;

/**
 * <b>Factory</b> pattern (Simple Factory + Factory Methods).
 *
 * <p>Centralizes the creation and wiring of the operation services. Callers ask
 * the factory for a ready-to-use service instead of using {@code new} and
 * knowing about the concrete classes or how the decorators are stacked.
 *
 * <p><b>Problem it solves:</b> before this, {@code App} created the concrete
 * services itself and would also have to know the exact decorator order
 * (basic -&gt; caching -&gt; logging). That knowledge is now in one place. If the
 * wiring changes (add a decorator, swap an implementation) only this factory
 * changes, and every client benefits automatically. This supports the
 * Dependency Inversion and Open/Closed principles.
 *
 * <p>Two flavors are offered:
 * <ul>
 *   <li><b>Factory Methods</b> - {@link #createMath()}, {@link #createText()},
 *       {@link #createCollections()} return a specific, type-safe service.</li>
 *   <li><b>Simple Factory</b> - {@link #create(OperationType)} returns any
 *       service chosen at runtime by an enum key, as the common
 *       {@link Operations} type.</li>
 * </ul>
 */
public final class OperationsFactory {

    /** The kinds of services this factory can build. */
    public enum OperationType {
        MATH,
        TEXT,
        COLLECTIONS
    }

    /** Utility factory: not meant to be instantiated. */
    private OperationsFactory() {
    }

    /**
     * Creates a fully-wired math service: the basic implementation wrapped with
     * caching and then logging decorators.
     *
     * @return a ready-to-use {@link MathOperations}
     */
    public static MathOperations createMath() {
        return new LoggingMathOperations(
                new CachingMathOperations(
                        new BasicMathOperations()));
    }

    /**
     * Creates a fully-wired text service: the basic implementation wrapped with
     * a logging decorator.
     *
     * @return a ready-to-use {@link TextOperations}
     */
    public static TextOperations createText() {
        return new LoggingTextOperations(new BasicTextOperations());
    }

    /**
     * Creates a fully-wired collection service: the basic implementation wrapped
     * with a logging decorator.
     *
     * @return a ready-to-use {@link CollectionOperations}
     */
    public static CollectionOperations createCollections() {
        return new LoggingCollectionOperations(new BasicCollectionOperations());
    }

    /**
     * Simple-factory entry point: builds a service chosen at runtime by its
     * {@link OperationType}.
     *
     * @param type which service to create
     * @return the requested service as the common {@link Operations} type
     * @throws IllegalArgumentException if {@code type} is {@code null}
     */
    public static Operations create(OperationType type) {
        if (type == null) {
            throw new IllegalArgumentException("Operation type must not be null");
        }
        switch (type) {
            case MATH:
                return createMath();
            case TEXT:
                return createText();
            case COLLECTIONS:
                return createCollections();
            default:
                throw new IllegalArgumentException("Unknown operation type: " + type);
        }
    }
}
