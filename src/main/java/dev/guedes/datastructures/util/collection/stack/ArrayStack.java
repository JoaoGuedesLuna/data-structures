/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : ArrayStack.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.stack;

import java.util.EmptyStackException;

import dev.guedes.datastructures.util.collection.list.ArrayList;

/**
 * A stack implementation backed by a dynamic array (ArrayList).
 * <p>
 * This class provides LIFO (last-in, first-out) stack operations
 * by extending a resizable array-based list. Elements are added and
 * removed from the end of the list to simulate a stack.
 *
 * @param <E> the type of elements in the stack
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public class ArrayStack<E> extends ArrayList<E> implements Stack<E> {
    public ArrayStack(int initialCapacity) { super(initialCapacity); }

    public ArrayStack() { super(); }

    @Override
    public E push(E element) {
        add(element);
        return element;
    }

    @Override
    public E pop() {
        if (isEmpty()) throw new EmptyStackException();
        return remove(size() - 1);
    }

    @Override
    public E peek() {
        if (isEmpty()) throw new EmptyStackException();
        return get(size() - 1);
    }

    @Override
    public int search(E element) {
        int index = lastIndexOf(element);
        return (index >= 0) ? size() - index : -1;
    }
}
