package com.desafioalura.forohub.dominios.topico;

import com.desafioalura.forohub.dominios.curso.Curso;
import com.desafioalura.forohub.dominios.usuario.DatosTopicoUsuario;

import java.time.LocalDateTime;

public record DatosDetalleTopico(

        Long id,

        String titulo,

        String mensaje,

        LocalDateTime fecha_creacion,

        Estados status,

        DatosTopicoUsuario autor,

        Curso curso
) {
    public DatosDetalleTopico(Topico datos){
        this(datos.getId(), datos.getTitulo(), datos.getMensaje(), datos.getFecha_creacion(), datos.getStatus(),
                new DatosTopicoUsuario(datos.getAutor().getId(), datos.getAutor().getNombre(), datos.getAutor().getCorreo_electronico(),
                        datos.getAutor().getPerfil()), datos.getCurso());
    }
}
