package com.desafioalura.forohub.dominios.perfil;


public record DatosDetallePerfil(
        Long id,
        String nombre
) {
    public DatosDetallePerfil(Perfil perfil) {
        this(perfil.getId(), perfil.getNombre());
    }
}
