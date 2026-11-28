package org.application.catalog.command.size;

public record CreateSizeCommand(
        String code,
        String name,
        int sortOrder
) {
}
