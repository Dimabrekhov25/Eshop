package org.application.catalog.command.material;

import java.util.UUID;

public record UpdateMaterialCommand(
        UUID id,
        String code,
        String name
) {
}
