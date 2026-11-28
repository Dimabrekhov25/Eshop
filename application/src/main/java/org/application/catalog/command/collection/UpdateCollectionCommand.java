package org.application.catalog.command.collection;

import java.util.UUID;

public record UpdateCollectionCommand(
        UUID id,
        String name,
        String slug,
        String story,
        String imageUrl,
        boolean archived
) {
}
