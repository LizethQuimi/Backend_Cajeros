package com.ecusol.cbs.web.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    private String usuario;
    private String password; // para el proyecto, puedes guardar plano
}
