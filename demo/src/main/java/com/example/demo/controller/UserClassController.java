package com.example.demo.controller;

import com.example.demo.dto.UserClassRequest;
import com.example.demo.dto.UserClassResponse;
import com.example.demo.repository.UserClassRepository;
import com.example.demo.service.UserClassService;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
@Data
public class UserClassController{

    private final UserClassService service;

    UserClassController(UserClassService service){
        this.service = service;
    }

    //Endpoints

    //Enpoint para obtener todos los usuarios
    //GET http://localhost:8080/users
    @GetMapping
    public List<UserClassResponse> getAllUsers(){
        return service.getAllUsers();
    }

    //Endpoint para crear un nuevo usuario

    //POST http://localhost:8080/users
    @PostMapping
    public UserClassResponse createUser(@RequestBody UserClassRequest request){

        return service.createUser(request);
    }

    //Endpoint para obtener un usuario por id
    //GET http://localhost:8080/users/{id}
    @GetMapping("/{id}")
    public UserClassResponse getUserById(@PathVariable Long id){

        return service.getUserById(id);
    }

    //Endpoint para actualizar un usuario por id
    //PUT http://localhost:8080/users/{id}
    @PutMapping("/{id}")
    public UserClassResponse updateUser(@PathVariable Long id, @RequestBody UserClassRequest  request){

        return service.updateUser(id, request);
    }

    //Endpoint para eliminar un usuario por id
    //DELETE http://localhost:8080/users/{id}
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable Long id){
        service.deleteUserById(id);
    }
}