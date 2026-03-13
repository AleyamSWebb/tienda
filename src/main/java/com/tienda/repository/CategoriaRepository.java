package com.tienda.repository;

import com.tienda.domain.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    
    public List<Categoria> findByActivoTrue();

    // 1. Método Derivado (Filtro base)
    public List<Categoria> findByActivoTrueAndDescripcionContainingIgnoreCase(String textoDescripcion);

    // 2. Consulta JPQL
    @Query("SELECT c FROM Categoria c JOIN c.productos p WHERE c.activo = true AND p.activo = true AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%', :textoDescripcion, '%')) GROUP BY c.idCategoria HAVING COUNT(p) >= :cantidadMinProductos ORDER BY COUNT(p) DESC")
    public List<Categoria> consultaAvanzadaCategoriaJPQL(String textoDescripcion, Long cantidadMinProductos);

    // 3. Consulta SQL Nativa
    @Query(nativeQuery = true, 
        value = "SELECT c.* FROM categoria c INNER JOIN producto p ON c.id_categoria = p.id_categoria WHERE c.activo = true AND p.activo = true AND LOWER(c.descripcion) LIKE LOWER(CONCAT('%', :textoDescripcion, '%')) GROUP BY c.id_categoria HAVING COUNT(p.id_producto) >= :cantidadMinProductos ORDER BY COUNT(p.id_producto) DESC")
    public List<Categoria> consultaAvanzadaCategoriaSQL(String textoDescripcion, Long cantidadMinProductos);
}