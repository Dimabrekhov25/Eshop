package org.application.catalog.service;

import catalog.Size;
import org.application.catalog.command.size.CreateSizeCommand;
import org.application.catalog.command.size.UpdateSizeCommand;
import org.application.catalog.dto.size.SizeResult;
import org.application.catalog.repository.SizeRepository;
import org.application.common.exception.ConflictException;
import org.application.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class SizeService {

    private final SizeRepository repository;

    public SizeService(SizeRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public SizeResult create(CreateSizeCommand command) {
        String code = normalizeCode(command.code());
        if (repository.existsByCode(code)) {
            throw new ConflictException("Size already exists: " + code);
        }
        Size saved = repository.save(new Size(code, command.name().trim(), command.sortOrder()));
        return toResult(saved);
    }

    @Transactional
    public SizeResult update(UpdateSizeCommand command) {
        Size size = getSize(command.id());
        String code = normalizeCode(command.code());
        if (!size.getCode().equals(code) && repository.existsByCode(code)) {
            throw new ConflictException("Size already exists: " + code);
        }
        size.setCode(code);
        size.setName(command.name().trim());
        size.setSortOrder(command.sortOrder());
        return toResult(size);
    }

    @Transactional
    public void delete(UUID id) {
        Size size = getSize(id);
        if (repository.isInUse(id)) {
            throw new ConflictException("Size is used by products and cannot be deleted: " + size.getCode());
        }
        size.softDelete();
    }

    public List<SizeResult> findAll() {
        return repository.findAll().stream()
                .map(this::toResult)
                .toList();
    }

    public SizeResult findById(UUID id) {
        return toResult(getSize(id));
    }

    private Size getSize(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Size", id));
    }

    // "xl " and "XL" are the same size: store codes trimmed and upper-case
    private String normalizeCode(String code) {
        return code.trim().toUpperCase(Locale.ROOT);
    }

    private SizeResult toResult(Size size) {
        return new SizeResult(size.getId(), size.getCode(), size.getName(), size.getSortOrder());
    }
}
