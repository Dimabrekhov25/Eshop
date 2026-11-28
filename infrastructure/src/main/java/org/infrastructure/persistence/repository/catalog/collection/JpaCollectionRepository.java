package org.infrastructure.persistence.repository.catalog.collection;

import catalog.Collection;
import org.application.catalog.repository.CollectionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCollectionRepository implements CollectionRepository {

    private final SpringDataCollectionRepository repository;

    public JpaCollectionRepository(SpringDataCollectionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Collection> findById(UUID id) {
        return repository.findByIdAndDeletedFalse(id);
    }

    @Override
    public Optional<Collection> findBySlug(String slug) {
        return repository.findBySlugAndDeletedFalse(slug);
    }

    @Override
    public List<Collection> findAll() {
        return repository.findAllByDeletedFalseOrderByNameAsc();
    }

    @Override
    public Collection save(Collection collection) {
        return repository.save(collection);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return repository.existsBySlugAndDeletedFalse(slug);
    }

    @Override
    public boolean isInUse(UUID collectionId) {
        return repository.existsActiveProductInCollection(collectionId);
    }
}
