-- Colors are identified by their case-insensitive name; the separate technical code is dropped.
ALTER TABLE colors DROP CONSTRAINT uq_colors_code;
ALTER TABLE colors DROP COLUMN code;

CREATE UNIQUE INDEX uq_colors_name_lower ON colors (LOWER(name));
