package org.application.catalog.service;

import catalog.Color;
import org.application.catalog.command.color.CreateColorCommand;
import org.application.catalog.command.color.UpdateColorCommand;
import org.application.catalog.dto.color.ColorResult;
import org.application.catalog.repository.ColorRepository;
import org.application.common.exception.ConflictException;
import org.application.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ColorService {

    private final ColorRepository repository;

    public ColorService(ColorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ColorResult create(CreateColorCommand command) {
        String name = command.name().trim();
        if (repository.existsByName(name)) {
            throw new ConflictException("Color already exists: " + name);
        }
        Color saved = repository.save(new Color(name, command.hexCode()));
        return toResult(saved);
    }

    @Transactional
    public ColorResult update(UpdateColorCommand command) {
        Color color = getColor(command.id());
        String name = command.name().trim();
        if (!color.getName().equalsIgnoreCase(name) && repository.existsByName(name)) {
            throw new ConflictException("Color already exists: " + name);
        }
        color.setName(name);
        color.setHexCode(command.hexCode());
        return toResult(color);
    }

    @Transactional
    public void delete(UUID id) {
        Color color = getColor(id);
        if (repository.isInUse(id)) {
            throw new ConflictException("Color is used by products and cannot be deleted: " + color.getName());
        }
        color.softDelete();
    }

    public List<ColorResult> findAll() {
        return repository.findAll().stream()
                .map(this::toResult)
                .toList();
    }

    public ColorResult findById(UUID id) {
        return toResult(getColor(id));
    }

    private Color getColor(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Color", id));
    }

    private ColorResult toResult(Color color) {
        return new ColorResult(color.getId(), color.getName(), color.getHexCode());
    }
}
