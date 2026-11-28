package org.application.catalog.command.size;

import java.util.UUID;

public record UpdateSizeCommand(
        UUID id,
        String code,
        String name,
        int sortOrder
) {
}
