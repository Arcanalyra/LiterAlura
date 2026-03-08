package com.boyerolyra.literalura.repository;

import com.boyerolyra.literalura.model.Autor;
import com.boyerolyra.literalura.model.Libro;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaRepository {

    private List<Libro> libros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();

    public void guardarLibro(Libro libro){
        libros.add(libro);
    }

    public List<Libro> listarLibros(){
        return libros;
    }

    public List<Autor> listarAutores(){
        return autores;
    }
}