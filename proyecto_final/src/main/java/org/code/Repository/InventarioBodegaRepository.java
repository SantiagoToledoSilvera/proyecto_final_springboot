package org.code.Repository;

import org.code.model.InventarioBodega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventarioBodegaRepository extends JpaRepository<InventarioBodega, Long> {
    boolean existsByBodegaId(Long bodegaId);
}
