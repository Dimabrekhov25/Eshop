package org.application.catalog.repository;

import catalog.Material;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MaterialRepository {
    Optional<Material> findById(UUID id);

    /** Materials ordered by name. */
    List<Material> findAll();

    Material save(Material material);

    boolean existsByCode(String code);

    /** true, если материал указан в составе хотя бы одного неудалённого товара */
    boolean isInUse(UUID materialId);
}
