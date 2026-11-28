-- A deleted (soft-deleted) size must not block creating a new size with the same code.
ALTER TABLE sizes DROP CONSTRAINT uq_sizes_code;
CREATE UNIQUE INDEX uq_sizes_code_active ON sizes (UPPER(code)) WHERE deleted = FALSE;
