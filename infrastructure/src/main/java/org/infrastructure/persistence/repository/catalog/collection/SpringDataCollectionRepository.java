package org.infrastructure.persistence.repository.catalog.collection;

import catalog.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataCollectionRepository extends JpaRepository<Collection, UUID> {
    List<Collection> findAllByDeletedFalseOrderByNameAsc();

    Optional<Collection> findByIdAndDeletedFalse(UUID id);

    Optional<Collection> findBySlugAndDeletedFalse(String slug);

    boolean existsBySlugAndDeletedFalse(String slug);

    @Query("""
            select case when count(p) > 0 then true else false end
            from Product p
            where p.collection.id = :collectionId and p.deleted = false
            """)
    boolean existsActiveProductInCollection(@Param("collectionId") UUID collectionId);
}
