/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : LinkedStack.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.stack;

import java.util.EmptyStackException;

import dev.guedes.datastructures.util.collection.list.DoublyLinkedList;

/**
 * A stack implementation backed by a doubly linked list.
 * <p>
 * This class provides typical stack (LIFO) operations by
 * extending a linked list where elements are added and
 * removed from the end of the list.
 *
 * @param <E> the type of elements stored in the stack
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public class LinkedStack<E> extends DoublyLinkedList<E> implements Stack<E> {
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
    public E peek () {
        if (isEmpty()) throw new EmptyStackException();
        return get(size() - 1);
    }

    @Override
    public int search(E element) {
        int index = lastIndexOf(element);
        return (index >= 0) ? size() - index : -1;
    }
}
