package org.application.catalog.repository;

import catalog.Color;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ColorRepository {
    Optional<Color> findById(UUID id);

    List<Color> findAll();

    Color save(Color color);

    boolean existsByName(String name);

    /** true, если цвет используется неудалёнными вариантами или картинками товаров */
    boolean isInUse(UUID colorId);
}
