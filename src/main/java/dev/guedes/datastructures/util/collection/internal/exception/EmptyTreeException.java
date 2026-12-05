/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : EmptyTreeException.java
 * Created on: 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.internal.exception;

/**
 * Unchecked exception thrown when an operation is attempted on an empty tree.
 * <p>
 * This runtime exception indicates that the tree contains no elements.
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public class EmptyTreeException extends RuntimeException {
    public EmptyTreeException() { super("Operation not allowed on an empty tree."); }
}
