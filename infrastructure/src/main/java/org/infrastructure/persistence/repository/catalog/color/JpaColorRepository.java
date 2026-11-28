package org.infrastructure.persistence.repository.catalog.color;

import catalog.Color;
import org.application.catalog.repository.ColorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaColorRepository implements ColorRepository {

    private final SpringDataColorRepository repository;

    public JpaColorRepository(SpringDataColorRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Color> findById(UUID id) {
        return repository.findByIdAndDeletedFalse(id);
    }

    @Override
    public List<Color> findAll() {
        return repository.findAllByDeletedIsFalse();
    }

    @Override
    public Color save(Color color) {
        return repository.save(color);
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByNameIgnoreCaseAndDeletedFalse(name);
    }

    @Override
    public boolean isInUse(UUID colorId) {
        return repository.existsActiveVariantWithColor(colorId)
                || repository.existsActiveImageWithColor(colorId);
    }
}
