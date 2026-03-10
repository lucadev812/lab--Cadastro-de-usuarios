package com.lab.lab.service;

import com.lab.lab.model.Usuario;
import com.lab.lab.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

   private final UsuarioRepository repository;

// GET- Listar toodos usuarios
   public List<Usuario> listar(){
       return repository.findAll();
   }

   //GET- buscar usuarios pelo id
   public Usuario buscar(Long id ){
       return repository.findById(id).orElse(null);
   }

//POST - criar usuarios
   public Usuario criar(Usuario usuario){
       return repository.save(usuario);
   }

//PUT- atualizar usuario
   public Usuario atualizar(Long id, Usuario dados){

       Usuario usuario = buscar(id);

       if (usuario != null){
           usuario.setName(dados.getName());
           usuario.setEmail(dados.getEmail());
           return repository.save(usuario);
       }
       return null;
   }
//DELETE- deletar usuario
public void deletar(Long id){
       repository.deleteById(id);
}

}
