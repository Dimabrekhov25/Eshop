package org.infrastructure.persistence.repository.catalog.material;

import catalog.Material;
import org.application.catalog.repository.MaterialRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaMaterialRepository implements MaterialRepository {

    private final SpringDataMaterialRepository repository;

    public JpaMaterialRepository(SpringDataMaterialRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Material> findById(UUID id) {
        return repository.findByIdAndDeletedFalse(id);
    }

    @Override
    public List<Material> findAll() {
        return repository.findAllByDeletedFalseOrderByNameAsc();
    }

    @Override
    public Material save(Material material) {
        return repository.save(material);
    }

    @Override
    public boolean existsByCode(String code) {
        return repository.existsByCodeIgnoreCaseAndDeletedFalse(code);
    }

    @Override
    public boolean isInUse(UUID materialId) {
        return repository.existsActiveProductWithMaterial(materialId);
    }
}
