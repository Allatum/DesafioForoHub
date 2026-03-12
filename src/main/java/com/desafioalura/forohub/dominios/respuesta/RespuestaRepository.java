package com.desafioalura.forohub.dominios.respuesta;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RespuestaRepository extends JpaRepository<Respuesta,Long> {
    boolean existsByMensaje(@NotBlank String mensaje);
}
