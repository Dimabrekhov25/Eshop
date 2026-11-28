package org.application.catalog.dto.color;

import java.util.UUID;

public record ColorResult(
     UUID id,
     String name,
     String hexCode
)
{}
