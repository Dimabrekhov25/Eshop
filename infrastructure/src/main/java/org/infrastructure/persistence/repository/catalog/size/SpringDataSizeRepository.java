package org.infrastructure.persistence.repository.catalog.size;

import catalog.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataSizeRepository extends JpaRepository<Size, UUID> {
    List<Size> findAllByDeletedFalseOrderBySortOrderAscCodeAsc();

    Optional<Size> findByIdAndDeletedFalse(UUID id);

    boolean existsByCodeIgnoreCaseAndDeletedFalse(String code);

    @Query("""
            select case when count(v) > 0 then true else false end
            from ProductVariant v
            where v.size.id = :sizeId and v.deleted = false
            """)
    boolean existsActiveVariantWithSize(@Param("sizeId") UUID sizeId);

    @Query("""
            select case when count(p) > 0 then true else false end
            from Product p
            where p.modelSize.id = :sizeId and p.deleted = false
            """)
    boolean existsActiveProductWithModelSize(@Param("sizeId") UUID sizeId);
}
