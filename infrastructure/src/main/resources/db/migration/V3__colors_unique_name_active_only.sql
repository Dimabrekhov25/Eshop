-- A deleted (soft-deleted) color must not block creating a new color with the same name.
DROP INDEX uq_colors_name_lower;
CREATE UNIQUE INDEX uq_colors_name_lower ON colors (LOWER(name)) WHERE deleted = FALSE;
