package org.application.catalog.command.collection;

public record CreateCollectionCommand(
        String name,
        String slug,
        String story,
        String imageUrl,
        boolean archived
) {
}
