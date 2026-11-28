package org.application.catalog.command.color;

import java.util.UUID;

public record UpdateColorCommand(
        UUID id,
        String name,
        String hexCode
) {
}
