package org.application.catalog.service;

import catalog.Material;
import org.application.catalog.command.material.CreateMaterialCommand;
import org.application.catalog.command.material.UpdateMaterialCommand;
import org.application.catalog.dto.material.MaterialResult;
import org.application.catalog.repository.MaterialRepository;
import org.application.common.exception.ConflictException;
import org.application.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class MaterialService {

    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public MaterialResult create(CreateMaterialCommand command) {
        String code = normalizeCode(command.code());
        if (repository.existsByCode(code)) {
            throw new ConflictException("Material already exists: " + code);
        }
        Material saved = repository.save(new Material(command.name().trim(), code));
        return toResult(saved);
    }

    @Transactional
    public MaterialResult update(UpdateMaterialCommand command) {
        Material material = getMaterial(command.id());
        String code = normalizeCode(command.code());
        if (!material.getCode().equals(code) && repository.existsByCode(code)) {
            throw new ConflictException("Material already exists: " + code);
        }
        material.setCode(code);
        material.setName(command.name().trim());
        return toResult(material);
    }

    @Transactional
    public void delete(UUID id) {
        Material material = getMaterial(id);
        if (repository.isInUse(id)) {
            throw new ConflictException("Material is used by products and cannot be deleted: " + material.getCode());
        }
        material.softDelete();
    }

    public List<MaterialResult> findAll() {
        return repository.findAll().stream()
                .map(this::toResult)
                .toList();
    }

    public MaterialResult findById(UUID id) {
        return toResult(getMaterial(id));
    }

    private Material getMaterial(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Material", id));
    }

    // "cotton " and "COTTON" are the same material: store codes trimmed and upper-case
    private String normalizeCode(String code) {
        return code.trim().toUpperCase(Locale.ROOT);
    }

    private MaterialResult toResult(Material material) {
        return new MaterialResult(material.getId(), material.getCode(), material.getName());
    }
}
