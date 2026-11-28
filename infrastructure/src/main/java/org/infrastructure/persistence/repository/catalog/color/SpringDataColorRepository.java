package org.infrastructure.persistence.repository.catalog.color;

import catalog.Color;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataColorRepository  extends JpaRepository<Color, UUID> {
   List<Color> findAllByDeletedIsFalse();
   Optional<Color> findByIdAndDeletedFalse(UUID id);
   boolean existsByNameIgnoreCaseAndDeletedFalse(String name);

   @Query("""
           select case when count(v) > 0 then true else false end
           from ProductVariant v
           where v.color.id = :colorId and v.deleted = false
           """)
   boolean existsActiveVariantWithColor(@Param("colorId") UUID colorId);

   @Query("""
           select case when count(i) > 0 then true else false end
           from ProductImage i
           where i.color.id = :colorId and i.deleted = false
           """)
   boolean existsActiveImageWithColor(@Param("colorId") UUID colorId);
}
