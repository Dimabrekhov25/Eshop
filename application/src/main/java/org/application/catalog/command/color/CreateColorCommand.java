package org.application.catalog.command.color;

public record CreateColorCommand(
        String name,
        String hexCode
) {
}
