package org.application.catalog.repository;

import catalog.Collection;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CollectionRepository {
    Optional<Collection> findById(UUID id);

    Optional<Collection> findBySlug(String slug);

    /** Collections ordered by name. */
    List<Collection> findAll();

    Collection save(Collection collection);

    boolean existsBySlug(String slug);

    /** true, если коллекция указана хотя бы у одного неудалённого товара */
    boolean isInUse(UUID collectionId);
}
