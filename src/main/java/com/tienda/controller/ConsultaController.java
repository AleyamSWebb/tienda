package com.tienda.controller;

import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("consultas")
public class ConsultaController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ConsultaController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("listado")
    public String listado(Model model) {
        var productos = productoService.getProductos(false);
        model.addAttribute("productos", productos);
        return "consultas/listado";
    }

    @PostMapping("consultaDerivada")
    public String consultaDerivida(@RequestParam() BigDecimal precioInf,
            @RequestParam() BigDecimal precioSup,
            Model model) {
        var productos = productoService.consultaDerivada(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }

    @PostMapping("consultaJPQL")
    public String consultaJPQL(@RequestParam() BigDecimal precioInf,
            @RequestParam() BigDecimal precioSup,
            Model model) {
        var productos = productoService.consultaJPQL(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }

    @PostMapping("consultaSQL")
    public String consultaSQL(@RequestParam() BigDecimal precioInf,
            @RequestParam() BigDecimal precioSup,
            Model model) {
        var productos = productoService.consultaSQL(precioInf, precioSup);
        model.addAttribute("productos", productos);
        model.addAttribute("precioInf", precioInf);
        model.addAttribute("precioSup", precioSup);
        return "consultas/listado";
    }

        @PostMapping("productoAvanzadoDerivada")
    public String productoAvanzadoDerivada(@RequestParam BigDecimal precioMin, @RequestParam BigDecimal precioMax, @RequestParam Integer existenciasMin, @RequestParam String descripcionCategoria, Model model) {
        var productos = productoService.consultaAvanzadaProductoDerivada(precioMin, precioMax, existenciasMin, descripcionCategoria);
        model.addAttribute("productos", productos);
        return "consultas/listado";
    }

    @PostMapping("productoAvanzadoJPQL")
    public String productoAvanzadoJPQL(@RequestParam BigDecimal precioMin, @RequestParam BigDecimal precioMax, @RequestParam Integer existenciasMin, @RequestParam String descripcionCategoria, Model model) {
        var productos = productoService.consultaAvanzadaProductoJPQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        model.addAttribute("productos", productos);
        return "consultas/listado";
    }

    @PostMapping("productoAvanzadoSQL")
    public String productoAvanzadoSQL(@RequestParam BigDecimal precioMin, @RequestParam BigDecimal precioMax, @RequestParam Integer existenciasMin, @RequestParam String descripcionCategoria, Model model) {
        var productos = productoService.consultaAvanzadaProductoSQL(precioMin, precioMax, existenciasMin, descripcionCategoria);
        model.addAttribute("productos", productos);
        return "consultas/listado";
    }

    @PostMapping("categoriaAvanzadaDerivada")
    public String categoriaAvanzadaDerivada(@RequestParam String textoDescripcion, @RequestParam Long cantidadMinProductos, Model model) {
        var categorias = categoriaService.consultaAvanzadaCategoriaDerivada(textoDescripcion, cantidadMinProductos);
        model.addAttribute("categorias", categorias); 
        return "categoria/listado"; 
    }

    @PostMapping("categoriaAvanzadaJPQL")
    public String categoriaAvanzadaJPQL(@RequestParam String textoDescripcion, @RequestParam Long cantidadMinProductos, Model model) {
        var categorias = categoriaService.consultaAvanzadaCategoriaJPQL(textoDescripcion, cantidadMinProductos);
        model.addAttribute("categorias", categorias);
        return "categoria/listado";
    }

    @PostMapping("categoriaAvanzadaSQL")
    public String categoriaAvanzadaSQL(@RequestParam String textoDescripcion, @RequestParam Long cantidadMinProductos, Model model) {
        var categorias = categoriaService.consultaAvanzadaCategoriaSQL(textoDescripcion, cantidadMinProductos);
        model.addAttribute("categorias", categorias);
        return "categoria/listado";
    }
}
