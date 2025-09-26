package com.example.demo.dto;

import lombok.Data;

@Data
//Permite tener una informacion de respuesta, de cara al cliente, va a la base de datos
public class UserClassRequest {
    private String nombre;
    private String email;
    private String telefono;
}
