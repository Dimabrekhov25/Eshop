package api.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CollectionRequest(
        @NotBlank
        @Size(max = 200)
        String name,

        @NotBlank
        @Size(max = 200)
        @Pattern(regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$",
                message = "slug must be lowercase letters, digits and hyphens")
        String slug,

        String story,

        @Size(max = 2048)
        String imageUrl,

        boolean archived
) {
}
