package com.boyerolyra.literalura.model;

public class Libro {

    private String titulo;
    private String idioma;
    private Autor autor;

    public Libro(String titulo, String idioma, Autor autor) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public Autor getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "\nLibro: " + titulo +
                "\nAutor: " + autor.getNombre() +
                "\nIdioma: " + idioma + "\n";
    }
}