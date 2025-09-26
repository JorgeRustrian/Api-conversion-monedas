package com.APIConversionMonedas.Repository;

import com.APIConversionMonedas.Entity.conversion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversionRepository extends JpaRepository<conversion,Integer> {
    List<conversion> findByMonedaOrigen(String moneda);
    List<conversion> findByMonedaDestino(String moneda);
    List<conversion> findTop10ByOrderByFechaAsc();

}
