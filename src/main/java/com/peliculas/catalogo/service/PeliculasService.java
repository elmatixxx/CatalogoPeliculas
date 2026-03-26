package com.peliculas.catalogo.service;

import org.springframework.stereotype.Service;
import com.peliculas.catalogo.repository.PeliculasRepository;
import java.util.List;

@Service
public class PeliculasService {

    private final PeliculasRepository repository;

    public PeliculasService(PeliculasRepository repository) {
        this.repository = repository;
    }

    public List<String> listar() {
        return repository.obtenerPeliculas();
    }

    public void agregar(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new RuntimeException("El nombre de la pelicula no puede estar vacio");
        }

        String existe = repository.buscarPeliculas(nombre);
        if (existe != null) {
            throw new RuntimeException("La pelicula " + nombre + " ya existe en el catalogo");
        }

        repository.agregarPelicula(nombre);
    }

    public void eliminar(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new RuntimeException("El nombre no puede estar vacio");
        }

        String existe = repository.buscarPeliculas(nombre);
        if (existe == null) {
            throw new RuntimeException("No se puede eliminar la pelicula " + nombre + " porque no existe");
        }

        repository.eliminarPelicula(nombre);
    }

    public void modificar(String antiguo, String nuevo) {
        if (antiguo == null || antiguo.trim().isEmpty()) {
            throw new RuntimeException("El nombre actual no puede estar vacio");
        }

        String existe = repository.buscarPeliculas(antiguo);
        if (existe == null) {
            throw new RuntimeException("No se puede modificar la pelicula " + antiguo + " porque no existe");
        }

        if (nuevo == null || nuevo.trim().isEmpty()) {
            throw new RuntimeException("El nuevo nombre no puede ser nulo ni vacio");
        }

        repository.actualizarPelicula(antiguo, nuevo);
    }

    public String buscarPeliculas(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new RuntimeException("El nombre no puede estar vacio");
        }

        String resultado = repository.buscarPeliculas(nombre);

        if (resultado != null) {
            return "Pelicula encontrada : " + resultado;
        } else {
            return "La pelicula " + nombre + " no existe en el catalogo";
        }
    }
}