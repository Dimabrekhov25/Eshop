package org.infrastructure.persistence.repository.catalog.size;

import catalog.Size;
import org.application.catalog.repository.SizeRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaSizeRepository implements SizeRepository {

    private final SpringDataSizeRepository repository;

    public JpaSizeRepository(SpringDataSizeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Size> findById(UUID id) {
        return repository.findByIdAndDeletedFalse(id);
    }

    @Override
    public List<Size> findAll() {
        return repository.findAllByDeletedFalseOrderBySortOrderAscCodeAsc();
    }

    @Override
    public Size save(Size size) {
        return repository.save(size);
    }

    @Override
    public boolean existsByCode(String code) {
        return repository.existsByCodeIgnoreCaseAndDeletedFalse(code);
    }

    @Override
    public boolean isInUse(UUID sizeId) {
        return repository.existsActiveVariantWithSize(sizeId)
                || repository.existsActiveProductWithModelSize(sizeId);
    }
}
