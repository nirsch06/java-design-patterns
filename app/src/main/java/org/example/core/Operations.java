package org.example.core;

/**
 * Common marker (super) type for every operation service in the system
 * ({@code MathOperations}, {@code TextOperations}, {@code CollectionOperations}).
 *
 * <p>It carries no methods on purpose; its single job is to give the
 * {@code OperationsFactory} one common return type, so a classic
 * <b>Simple Factory</b> can create any service by an enum key
 * ({@code create(OperationType)}) while still respecting the
 * Dependency Inversion Principle (clients depend on abstractions).
 */
public interface Operations {
}
