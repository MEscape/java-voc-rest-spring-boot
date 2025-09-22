package com.rest.api.config.mapper;

import java.util.List;

/**
 * Interface for mapping between two types.
 *
 * @param <A> Type of source object.
 * @param <B> Type of destination object.
 */
public interface Mapper<A, B> {
    /**
     * Maps an object of type A to an object of type B.
     *
     * @param a Object of type A to be mapped.
     * @return Object of type B after mapping.
     */
    B mapTo(A a);

    /**
     * Maps an object of type B back to an object of type A.
     *
     * @param b Object of type B to be mapped.
     * @return Object of type A after mapping.
     */
    A mapFrom(B b);

    /**
     * Maps a list of objects of type A to a list of objects of type B.
     *
     * @param sourceList List of objects of type A to be mapped.
     * @return List of objects of type B after mapping.
     */
    List<B> mapListTo(List<A> sourceList);
}
