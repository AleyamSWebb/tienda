package com.tienda.service;

import com.tienda.domain.Categoria;
import com.tienda.domain.Producto;
import com.tienda.repository.CategoriaRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private FirebaseStorageService firebaseStorageService;

    @Transactional(readOnly = true)
    public List<Categoria> getCategorias(boolean activo) {
        if (activo) { // Sólo activos
            return categoriaRepository.findByActivoTrue();
        }
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Categoria> getCategoria(Integer idCategoria) { // Cambiado a Integer
        return categoriaRepository.findById(idCategoria);
    }

    @Transactional
    public void save(Categoria categoria, MultipartFile imagenFile) {
        categoria = categoriaRepository.save(categoria);
        if (!imagenFile.isEmpty()) { 
            try {
                String rutaImagen = firebaseStorageService.uploadImage(
                        imagenFile, "categoria", 
                        categoria.getIdCategoria());
                categoria.setRutaImagen(rutaImagen);
                categoriaRepository.save(categoria);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Transactional
    public void delete(Integer idCategoria) { // Cambiado a Integer
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new IllegalArgumentException("La categoría con ID " + idCategoria + " no existe.");
        }
        try {
            categoriaRepository.deleteById(idCategoria);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar la categoria. Tiene datos asociados.", e);
        }
    }

    @Transactional(readOnly = true)
    public List<Categoria> consultaAvanzadaCategoriaDerivada(String textoDescripcion, Long cantidadMinProductos) {
        List<Categoria> categorias = categoriaRepository.findByActivoTrueAndDescripcionContainingIgnoreCase(textoDescripcion);
        return categorias.stream()
                .filter(c -> c.getProductos().stream().filter(Producto::isActivo).count() >= cantidadMinProductos)
                .sorted((c1, c2) -> Long.compare(
                        c2.getProductos().stream().filter(Producto::isActivo).count(), 
                        c1.getProductos().stream().filter(Producto::isActivo).count()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Categoria> consultaAvanzadaCategoriaJPQL(String textoDescripcion, Long cantidadMinProductos) {
        return categoriaRepository.consultaAvanzadaCategoriaJPQL(textoDescripcion, cantidadMinProductos);
    }

    @Transactional(readOnly = true)
    public List<Categoria> consultaAvanzadaCategoriaSQL(String textoDescripcion, Long cantidadMinProductos) {
        return categoriaRepository.consultaAvanzadaCategoriaSQL(textoDescripcion, cantidadMinProductos);
    }

}