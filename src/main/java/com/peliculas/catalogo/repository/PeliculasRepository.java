package com.peliculas.catalogo.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PeliculasRepository {

    private List<String> peliculas = new ArrayList<>();

    public PeliculasRepository(){
        peliculas.add("IronMan 3");
        peliculas.add("Hulk 1");
        peliculas.add("Thor 2");
        peliculas.add("SpiderMan 2");
    }

    public List<String> obtenerPeliculas(){
        return peliculas;
    }

    public void agregarPelicula(String nombre){      
        peliculas.add(nombre);       
    }

    public void eliminarPelicula(String nombre){    
        peliculas.remove(nombre);    
    }

    public void actualizarPelicula(String antiguo, String nuevo){
        int index = peliculas.indexOf(antiguo);
        if(index != -1){
            peliculas.set(index,nuevo);
        }
    }

    public String buscarPeliculas(String nombre){
        if (nombre == null || nombre.trim().isEmpty()) {
            return null;
        }
        if (peliculas.contains(nombre)){
            return nombre;
        }
        return null;
    }
}