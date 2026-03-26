package com.peliculas.catalogo.controller;

import com.peliculas.catalogo.service.PeliculasService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/peliculas")
public class PeliculasController {

    private final PeliculasService service;
    
    public PeliculasController(PeliculasService service){
        this.service = service;
    }

    @GetMapping("/listar")
    public List<String> listar(){
        return service.listar();
    }
    
    @PostMapping("/agregar")
    public String agregar(@RequestBody Map<String, String> body){
        try {
            String nombre = body.get("nombre");

            if (nombre == null || nombre.trim().isEmpty()) {
                return "El nombre de la pelicula no puede estar vacio";
            }

            service.agregar(nombre);
            return "La Pelicula " + nombre + " se agrego con exito";

        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @DeleteMapping("/eliminar")
    public String eliminar(@RequestBody Map<String, String> body){
        try {
            String nombre = body.get("nombre");

            if (nombre == null || nombre.trim().isEmpty()) {
                return "El nombre no puede estar vacio";
            }

            service.eliminar(nombre);
            return "La pelicula fue eliminada con exito";

        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @PutMapping("/modificar")
    public String actualizar(@RequestBody Map<String, String> body) {
        try {
            String antiguo = body.get("antiguo");
            String nuevo = body.get("nuevo");

            if (antiguo == null || antiguo.trim().isEmpty()) {
                return "El nombre actual no puede estar vacio";
            }

            if (nuevo == null || nuevo.trim().isEmpty()) {
                return "El nuevo nombre no puede estar vacio";
            }

            service.modificar(antiguo, nuevo);
            return "La Pelicula: " + antiguo + " ha sido actualizada a " + nuevo;

        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/buscar/{nombre}")
    public String buscar(@PathVariable String nombre){
        try {
            if (nombre == null || nombre.trim().isEmpty()) {
                return "El nombre no puede estar vacio";
            }

            return service.buscarPeliculas(nombre);

        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }
}