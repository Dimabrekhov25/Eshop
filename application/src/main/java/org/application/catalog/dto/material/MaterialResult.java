package org.application.catalog.dto.material;

import java.util.UUID;

public record MaterialResult(
        UUID id,
        String code,
        String name
) {
}
