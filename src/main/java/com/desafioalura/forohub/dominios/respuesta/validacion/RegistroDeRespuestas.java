package com.desafioalura.forohub.dominios.respuesta.validacion;

import com.desafioalura.forohub.dominios.respuesta.DatosDetalleRespuesta;
import com.desafioalura.forohub.dominios.respuesta.DatosRegistroRespuesta;
import com.desafioalura.forohub.dominios.respuesta.Respuesta;
import com.desafioalura.forohub.dominios.respuesta.RespuestaRepository;
import com.desafioalura.forohub.dominios.topico.Topico;
import com.desafioalura.forohub.dominios.topico.TopicoRepository;
import com.desafioalura.forohub.dominios.usuario.Usuario;
import com.desafioalura.forohub.dominios.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistroDeRespuestas {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RespuestaRepository respuestaRepository;

    public DatosDetalleRespuesta registrar(DatosRegistroRespuesta datos){
        boolean existeDuplicado = respuestaRepository.existsByMensaje(datos.mensaje());
        if(existeDuplicado){
            throw new IllegalArgumentException("Ya existe una respuesta con el mismo mensaje.");
        }

        Topico topico = topicoRepository.findById(datos.idTopico())
                .orElseThrow(() -> new EntityNotFoundException("Topico no encontrado"));

        Usuario usuario = usuarioRepository.findById(datos.idAutor())
                .orElseThrow(() -> new EntityNotFoundException("Usuario No encontrado"));

        Respuesta respuesta = new Respuesta(datos, topico, usuario);
        respuestaRepository.save(respuesta);
        return new DatosDetalleRespuesta(respuesta);


    }

}
