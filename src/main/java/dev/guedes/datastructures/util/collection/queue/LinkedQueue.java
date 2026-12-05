/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : LinkedQueue.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.queue;

import java.util.NoSuchElementException;

import dev.guedes.datastructures.util.collection.list.SinglyLinkedList;

/**
 * A queue implementation backed by a singly linked list.
 * <p>
 * This class provides FIFO (First-In-First-Out) behavior where elements are added
 * at the end and removed from the front.
 *
 * @param <E> the type of elements stored in the queue
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public class LinkedQueue<E> extends SinglyLinkedList<E> implements Queue<E> {
    @Override
    public boolean offer(E element) { return add(element); }

    @Override
    public E poll() { return isEmpty() ? null : remove(0); }

    @Override
    public E remove() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty. Cannot remove element.");
        return remove(0);
    }

    @Override
    public E peek() { return isEmpty() ? null : get(0); }

    @Override
    public E element() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty. Cannot retrieve element.");
        return get(0);
    }
}
