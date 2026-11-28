package api.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ColorRequest(
        @NotBlank
        @Size(max = 200)
        String name,

        @Pattern(regexp = "^#[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?$",
                message = "hexCode must look like #RRGGBB or #RRGGBBAA")
        String hexCode
) {
}
