package org.application.catalog.dto.size;

import java.util.UUID;

public record SizeResult(
        UUID id,
        String code,
        String name,
        int sortOrder
) {
}
