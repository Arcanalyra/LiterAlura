package com.boyerolyra.literalura.service;

import com.boyerolyra.literalura.api.ConsumoAPI;
import com.boyerolyra.literalura.dto.DatosLibro;
import com.boyerolyra.literalura.dto.DatosRespuesta;
import com.boyerolyra.literalura.util.ConvertidorDatos;

import java.util.List;

public class LibroService {

    private ConsumoAPI consumo = new ConsumoAPI();
    private ConvertidorDatos convertidor = new ConvertidorDatos();

    private final String URL = "https://gutendex.com/books/?search=";

    public DatosLibro buscarLibro(String titulo){

        String json = consumo.obtenerDatos(URL + titulo.replace(" ","%20"));

        DatosRespuesta respuesta =
                convertidor.obtenerDatos(json, DatosRespuesta.class);

        List<DatosLibro> libros = respuesta.resultados();

        if(libros.isEmpty()){
            return null;
        }

        return libros.get(0);
    }

}