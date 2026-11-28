package org.application.catalog.command.material;

public record CreateMaterialCommand(
        String code,
        String name
) {
}
