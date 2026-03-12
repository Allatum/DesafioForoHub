package com.desafioalura.forohub.dominios.topico;

public record DatosActualizarTopico (

        String titulo,
        String mensaje,
        Estados status,
        Long autor,
        Long curso
){
}
