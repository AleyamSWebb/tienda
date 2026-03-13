package com.tienda.repository;

import com.tienda.domain.Producto;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    public List<Producto> findByActivoTrue();

    //Consulta derivada que recupera los producto de un rango de precio y los ordena por precio ascendentemente
    public List<Producto> findByPrecioBetweenOrderByPrecioAsc(BigDecimal precioInf, BigDecimal precioSup);

    //Consulta JPQL que recupera los producto de un rango de precio y los ordena por precio ascendentemente
    @Query(value = "SELECT p FROM Producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaJPQL(BigDecimal precioInf, BigDecimal precioSup);

    //Consulta SQL que recupera los producto de un rango de precio y los ordena por precio ascendentemente
    @Query(nativeQuery = true,
            value = "SELECT * FROM producto p WHERE p.precio BETWEEN :precioInf AND :precioSup ORDER BY p.precio ASC")
    public List<Producto> consultaSQL(BigDecimal precioInf, BigDecimal precioSup);

    // 1. Método Derivado
    public List<Producto> findByActivoTrueAndPrecioBetweenAndExistenciasGreaterThanEqualAndCategoriaActivoTrueAndCategoriaDescripcionContainingIgnoreCaseOrderByPrecioAsc(
        BigDecimal precioMin, BigDecimal precioMax, Integer existenciasMin, String descripcionCategoria);

    // 2. Consulta JPQL
    @Query("SELECT p FROM Producto p JOIN p.categoria c WHERE p.activo = true AND p.precio BETWEEN :precioMin AND :precioMax AND p.existencias >= :existenciasMin AND c.activo = true AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%', :descripcionCategoria, '%')) ORDER BY p.precio ASC")
    public List<Producto> consultaAvanzadaProductoJPQL(BigDecimal precioMin, BigDecimal precioMax, Integer existenciasMin, String descripcionCategoria);

    // 3. Consulta SQL Nativa
    @Query(nativeQuery = true, 
        value = "SELECT p.* FROM producto p INNER JOIN categoria c ON p.id_categoria = c.id_categoria WHERE p.activo = true AND p.precio BETWEEN :precioMin AND :precioMax AND p.existencias >= :existenciasMin AND c.activo = true AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%', :descripcionCategoria, '%')) ORDER BY p.precio ASC")
    public List<Producto> consultaAvanzadaProductoSQL(BigDecimal precioMin, BigDecimal precioMax, Integer existenciasMin, String descripcionCategoria);
}
