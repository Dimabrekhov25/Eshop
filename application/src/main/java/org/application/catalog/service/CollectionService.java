package org.application.catalog.service;

import catalog.Collection;
import org.application.catalog.command.collection.CreateCollectionCommand;
import org.application.catalog.command.collection.UpdateCollectionCommand;
import org.application.catalog.dto.collection.CollectionResult;
import org.application.catalog.repository.CollectionRepository;
import org.application.common.exception.ConflictException;
import org.application.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class CollectionService {

    private final CollectionRepository repository;

    public CollectionService(CollectionRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public CollectionResult create(CreateCollectionCommand command) {
        String slug = command.slug().trim();
        if (repository.existsBySlug(slug)) {
            throw new ConflictException("Collection already exists: " + slug);
        }
        Collection collection = new Collection(command.name().trim(), slug);
        collection.setStory(command.story());
        collection.setImageUrl(command.imageUrl());
        collection.setArchived(command.archived());
        return toResult(repository.save(collection));
    }

    @Transactional
    public CollectionResult update(UpdateCollectionCommand command) {
        Collection collection = getCollection(command.id());
        String slug = command.slug().trim();
        if (!collection.getSlug().equals(slug) && repository.existsBySlug(slug)) {
            throw new ConflictException("Collection already exists: " + slug);
        }
        collection.setName(command.name().trim());
        collection.setSlug(slug);
        collection.setStory(command.story());
        collection.setImageUrl(command.imageUrl());
        collection.setArchived(command.archived());
        return toResult(collection);
    }

    @Transactional
    public void delete(UUID id) {
        Collection collection = getCollection(id);
        if (repository.isInUse(id)) {
            throw new ConflictException("Collection is used by products and cannot be deleted: " + collection.getSlug());
        }
        collection.softDelete();
    }

    public List<CollectionResult> findAll() {
        return repository.findAll().stream()
                .map(this::toResult)
                .toList();
    }

    public CollectionResult findBySlug(String slug) {
        return repository.findBySlug(slug)
                .map(this::toResult)
                .orElseThrow(() -> new NotFoundException("Collection", slug));
    }

    private Collection getCollection(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Collection", id));
    }

    private CollectionResult toResult(Collection c) {
        return new CollectionResult(c.getId(), c.getName(), c.getSlug(),
                c.getStory(), c.getImageUrl(), c.isArchived());
    }
}
