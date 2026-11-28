-- A deleted (soft-deleted) material must not block creating a new material with the same code.
ALTER TABLE materials DROP CONSTRAINT uq_materials_code;
CREATE UNIQUE INDEX uq_materials_code_active ON materials (UPPER(code)) WHERE deleted = FALSE;
