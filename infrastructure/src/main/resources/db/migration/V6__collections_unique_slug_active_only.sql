-- A deleted (soft-deleted) collection must not block creating a new collection with the same slug.
ALTER TABLE collections DROP CONSTRAINT uq_collections_slug;
CREATE UNIQUE INDEX uq_collections_slug_active ON collections (slug) WHERE deleted = FALSE;
