package org.infrastructure.persistence.repository.catalog.material;

import catalog.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataMaterialRepository extends JpaRepository<Material, UUID> {
    List<Material> findAllByDeletedFalseOrderByNameAsc();

    Optional<Material> findByIdAndDeletedFalse(UUID id);

    boolean existsByCodeIgnoreCaseAndDeletedFalse(String code);

    @Query("""
            select case when count(pm) > 0 then true else false end
            from ProductMaterial pm
            where pm.material.id = :materialId and pm.product.deleted = false
            """)
    boolean existsActiveProductWithMaterial(@Param("materialId") UUID materialId);
}
