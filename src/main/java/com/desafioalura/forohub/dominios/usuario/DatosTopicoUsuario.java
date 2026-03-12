package com.desafioalura.forohub.dominios.usuario;

import com.desafioalura.forohub.dominios.perfil.Perfil;

public record DatosTopicoUsuario(
        Long id,
        String nombre,
        String correoElectronico,
        Perfil perfil
) {
    public DatosTopicoUsuario(Usuario datos){
        this(datos.getId(), datos.getNombre(), datos.getCorreo_electronico(), datos.getPerfil());
    }
}
