/*
 * Copyright (c) 2026 João Guedes
 * Licensed under the MIT License. See LICENSE in the project root for details.
 *
 * Project : Data Structures
 * File : Set.java
 * Created on : 2026-11-27 14:00
 * Last modified: 2026-11-27 14:00
 *
 * Author : João Guedes
 * GitHub : https://github.com/JoaoGuedesLuna
 */

package dev.guedes.datastructures.util.collection.set;

import dev.guedes.datastructures.util.collection.Collection;

/**
 * A collection that contains no duplicate elements.
 *
 * <p>More formally, sets contain at most one occurrence of each element. They model
 * the mathematical concept of a set and are typically used when uniqueness is a requirement.
 *
 * <p>This interface extends {@link Collection} but does not declare new methods. Implementations
 * must override modification methods (like {@code add}, {@code set}, etc.) to enforce uniqueness.
 *
 * @param <E> the type of elements maintained by this set
 *
 * @see Collection
 *
 * @author João Guedes (<a href="https://github.com/JoaoGuedesLuna">GitHub</a>)
 * @since 2026-11-27
 */
public interface Set<E> extends Collection<E> {}
