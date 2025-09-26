package com.example.demo.service;

import com.example.demo.dto.UserClassRequest;
import com.example.demo.dto.UserClassResponse;
import com.example.demo.model.UserClass;
import com.example.demo.repository.UserClassRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data

public class UserClassService {

    private final UserClassRepository repository;


    public UserClassService(UserClassRepository repository) {
        this.repository = repository;
    }

    // Aquí irían los métodos para manejar la lógica de negocio relacionada con UserClass

    //Metodo POST para crear un nuevo usuario

    public UserClassResponse createUser(UserClassRequest request){
        UserClass entity = new UserClass();
        entity.setNombre(request.getNombre());
        entity.setEmail(request.getEmail());
        entity.setTelefono(request.getTelefono());

        UserClass guardado = repository.save(entity);

        return new UserClassResponse(guardado.getId(), guardado.getNombre(),guardado.getEmail(),guardado.getTelefono());

    }

    //Metodo GET para listar todos los usuarios

    public List<UserClassResponse> getAllUsers(){
        List<UserClass> entity = repository.findAll();
        return entity.stream().map(user -> new UserClassResponse(user.getId(), user.getNombre(), user.getEmail(), user.getTelefono())).toList();
    }

    //Metodo GET para buscar un usuario por id

    public UserClassResponse getUserById(Long id){
        UserClass entity = repository.findById(id).orElseThrow( () -> new RuntimeException("Usuario no encontrado"));

        return new UserClassResponse(entity.getId(), entity.getNombre(), entity.getEmail(), entity.getTelefono());
    }

    //Metodo Put para actualizar un usuario por id

    public UserClassResponse updateUser(Long id, UserClassRequest request){

        UserClass entity = repository.findById(id).orElseThrow( () -> new RuntimeException("Usuario no encontrado"));

        entity.setNombre(request.getNombre());
        entity.setEmail(request.getEmail());
        entity.setTelefono(request.getTelefono());

        UserClass actualizado = repository.save(entity);

        return new UserClassResponse(actualizado.getId(), actualizado.getNombre(), actualizado.getEmail(), actualizado.getTelefono());
    }

    //Metodo DELETE para eliminar un usuario por id

    public void deleteUserById(Long id){
        if(!repository.existsById(id))
            throw new RuntimeException("Usuario no encontrado");

        repository.deleteById(id);

    }
}