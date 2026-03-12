package com.desafioalura.forohub.dominios.topico.validacion;

import com.desafioalura.forohub.dominios.curso.Curso;
import com.desafioalura.forohub.dominios.curso.CursoRepository;
import com.desafioalura.forohub.dominios.topico.DatosDetalleTopico;
import com.desafioalura.forohub.dominios.topico.DatosRegistroTopico;
import com.desafioalura.forohub.dominios.topico.Topico;
import com.desafioalura.forohub.dominios.topico.TopicoRepository;
import com.desafioalura.forohub.dominios.usuario.Usuario;
import com.desafioalura.forohub.dominios.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistroDeTopicos {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public DatosDetalleTopico registrar(DatosRegistroTopico datosRegistroTopico){
        boolean existeDuplicado = topicoRepository.existsByTituloAndMensaje(datosRegistroTopico.titulo(), datosRegistroTopico.mensaje());
        if(existeDuplicado){
            throw new IllegalArgumentException("YA existe un tópico con el mismo titulo");
        }

        Usuario autor = usuarioRepository.findById(datosRegistroTopico.autor())
                .orElseThrow(() -> new EntityNotFoundException("Autor No encontrado"));

        Curso curso = cursoRepository.findById(datosRegistroTopico.curso())
                .orElseThrow(() -> new EntityNotFoundException("CUrso no encontrado"));

        Topico topico = new Topico(datosRegistroTopico, autor, curso);
        topicoRepository.save(topico);
        return new DatosDetalleTopico(topico);
    }
}
