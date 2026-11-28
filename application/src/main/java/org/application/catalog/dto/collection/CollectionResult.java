package org.application.catalog.dto.collection;

import java.util.UUID;

public record CollectionResult(
        UUID id,
        String name,
        String slug,
        String story,
        String imageUrl,
        boolean archived
) {
}
