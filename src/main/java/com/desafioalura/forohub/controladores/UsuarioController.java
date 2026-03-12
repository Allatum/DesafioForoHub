package com.desafioalura.forohub.controladores;

import com.desafioalura.forohub.dominios.perfil.PerfilRepository;
import com.desafioalura.forohub.dominios.usuario.DatosDetalleUsuario;
import com.desafioalura.forohub.dominios.usuario.DatosRegistroUsuario;
import com.desafioalura.forohub.dominios.usuario.Usuario;
import com.desafioalura.forohub.dominios.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    @PostMapping
    @Transactional
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroUsuario datos,
                                    UriComponentsBuilder uriComponentsBuilder){
        var perfil = perfilRepository.findById(datos.idPerfil())
                .orElseThrow(()-> new RuntimeException("Perfil no encontrado"));

        var usuario = new Usuario(datos.nombre(), datos.correoElectronico(),
                datos.contrasena(), perfil);

        usuarioRepository.save(usuario);

        var datosDetalleUser = new DatosDetalleUsuario(usuario);
        //return ResponseEntity.status(HttpStatus.CREATED).body(datosDetalleUser);
        var uri = uriComponentsBuilder.path("/cursos/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(datosDetalleUser);

    }

    @GetMapping
    public ResponseEntity<Page<DatosDetalleUsuario>> listar(@PageableDefault(page=0, size=10)Pageable paginacion){
        var page = usuarioRepository.findAll(paginacion).map(DatosDetalleUsuario::new);
        return ResponseEntity.ok(page);
    }
}
