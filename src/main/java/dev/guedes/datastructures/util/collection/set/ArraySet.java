/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : ArraySet.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.set;

import dev.guedes.datastructures.util.collection.list.ArrayList;

/**
 * A set implementation backed by an array-based list, ensuring element uniqueness.
 *
 * <p>Extends {@link ArrayList} and overrides modification methods to prevent duplicates.
 *
 * @param <E> the type of elements maintained by this set
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public class ArraySet<E> extends ArrayList<E> implements Set<E> {
    public ArraySet(int initialCapacity) { super(initialCapacity); }

    public ArraySet() { super(); }

    /**
     * Adds the specified element if it is not already present in the set.
     *
     * @param element the element to be added
     * @return {@code true} if the element was successfully added, {@code false} if it was a duplicate
     */
    @Override
    public boolean add(E element) { return !contains(element) && super.add(element); }

    /**
     * Inserts the specified element at the specified position if it is not already present in the set.
     *
     * @param index the position at which to insert the element
     * @param element the element to insert
     */
    @Override
    public void add(int index, E element) { if (!contains(element)) super.add(index, element); }

    /**
     * Replaces the element at the specified index if the new element is not already present.
     *
     * @param index the index of the element to replace
     * @param element the new element
     * @return the previous element if replacement occurred, or the same element if not
     */
    @Override
    public E set(int index, E element) { return contains(element) ? get(index) : super.set(index, element); }
}
