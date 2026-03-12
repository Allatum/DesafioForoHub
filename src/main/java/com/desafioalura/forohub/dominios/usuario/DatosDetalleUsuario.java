package com.desafioalura.forohub.dominios.usuario;

public record DatosDetalleUsuario(
        Long id,
        String nombre,
        String correoElectronico,
        String contrasena,
        Long idPerfil
) {
    public DatosDetalleUsuario(Usuario datos){
        this(datos.getId(), datos.getNombre(), datos.getCorreo_electronico(),datos.getContrasena(),datos.getPerfil().getId());
    }
}
