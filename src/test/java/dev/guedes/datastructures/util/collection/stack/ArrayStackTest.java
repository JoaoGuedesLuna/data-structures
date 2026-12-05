/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : ArrayStackTest.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.stack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for {@link ArrayStack}.
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
class ArrayStackTest extends StackTest {
    @Override
    protected Stack<Integer> createStack() { return new ArrayStack<>(1); }

    @Test
    void constructor_ShouldThrowException_WhenInitialCapacityIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack<>(-1));
    }

    @Test
    void constructor_ShouldCreateInstance_WhenInitialCapacityIsZero() {
        assertDoesNotThrow(() -> new ArrayStack<>(0));
    }

    @Test
    void constructor_ShouldCreateInstance_WhenInitialCapacityIsPositive() {
        assertDoesNotThrow(() -> new ArrayStack<>(1));
    }

    @Test
    void constructor_ShouldCreateListWithDefaultCapacity_WhenNoArgsConstructorIsUsed() {
        assertDoesNotThrow(() -> new ArrayStack<>());
    }
}
