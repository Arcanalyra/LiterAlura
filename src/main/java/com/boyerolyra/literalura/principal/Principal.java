package com.boyerolyra.literalura.principal;

import com.boyerolyra.literalura.api.ConsumoAPI;
import com.boyerolyra.literalura.dto.DatosAutor;
import com.boyerolyra.literalura.dto.DatosLibro;
import com.boyerolyra.literalura.dto.DatosRespuesta;
import com.boyerolyra.literalura.model.Autor;
import com.boyerolyra.literalura.model.Libro;
import com.boyerolyra.literalura.util.ConvertidorDatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConvertidorDatos convertidor = new ConvertidorDatos();

    private List<Libro> libros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();

    private static final String URL =
            "https://gutendex.com/books/?search=";

    public void muestraMenu(){

        int opcion = -1;

        while(opcion != 0){

            System.out.println("""
                    
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en determinado año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    """);

            if(teclado.hasNextInt()){
                opcion = teclado.nextInt();
                teclado.nextLine();
            }

            switch (opcion){

                case 1 -> buscarLibro();
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> autoresVivos();
                case 5 -> librosPorIdioma();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibro(){

        System.out.println("Ingrese el titulo del libro:");

        String titulo = teclado.nextLine();

        String json = consumo.obtenerDatos(URL + titulo.replace(" ","%20"));

        DatosRespuesta respuesta =
                convertidor.obtenerDatos(json, DatosRespuesta.class);

        if(respuesta.resultados().isEmpty()){
            System.out.println("Libro no encontrado");
            return;
        }

        DatosLibro datosLibro = respuesta.resultados().get(0);

        if(libros.stream().anyMatch(l ->
                l.getTitulo().equalsIgnoreCase(datosLibro.titulo()))){
            System.out.println("Este libro ya está registrado");
            return;
        }

        DatosAutor datosAutor = datosLibro.autores().get(0);

        Autor autor = new Autor(
                datosAutor.nombre(),
                datosAutor.nacimiento() == null ? 0 : datosAutor.nacimiento(),
                datosAutor.fallecimiento() == null ? 0 : datosAutor.fallecimiento()
        );

        Libro libro = new Libro(
                datosLibro.titulo(),
                datosLibro.idiomas().get(0),
                autor
        );

        libros.add(libro);

        if(autores.stream().noneMatch(a ->
                a.getNombre().equalsIgnoreCase(autor.getNombre()))){
            autores.add(autor);
        }

        System.out.println(libro);
    }

    private void listarLibros(){

        if(libros.isEmpty()){
            System.out.println("No hay libros registrados");
            return;
        }

        libros.forEach(System.out::println);
    }

    private void listarAutores(){

        if(autores.isEmpty()){
            System.out.println("No hay autores registrados");
            return;
        }

        autores.forEach(System.out::println);
    }

    private void autoresVivos(){

        System.out.println("Ingrese el año:");

        int anio = teclado.nextInt();
        teclado.nextLine();

        autores.stream()
                .filter(a -> a.estaVivoEn(anio))
                .forEach(System.out::println);
    }

    private void librosPorIdioma(){

        System.out.println("""
                Ingrese idioma:
                en - inglés
                es - español
                fr - francés
                """);

        String idioma = teclado.nextLine();

        libros.stream()
                .filter(l -> l.getIdioma().equalsIgnoreCase(idioma))
                .forEach(System.out::println);
    }
}