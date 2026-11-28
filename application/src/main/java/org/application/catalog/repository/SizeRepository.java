package org.application.catalog.repository;

import catalog.Size;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SizeRepository {
    Optional<Size> findById(UUID id);

    /** Sizes ordered by sortOrder (S, M, L, ...). */
    List<Size> findAll();

    Size save(Size size);

    boolean existsByCode(String code);

    /** true, если размер используется неудалёнными вариантами или как размер модели у неудалённых товаров */
    boolean isInUse(UUID sizeId);
}
