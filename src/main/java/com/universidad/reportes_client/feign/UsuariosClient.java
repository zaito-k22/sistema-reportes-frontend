package com.universidad.reportes_client.feign;

import com.universidad.reportes_client.dto.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "usuarios-api", url = "${api.reportes.url}")
public interface UsuariosClient {
    
    @GetMapping("/usuarios")
    List<UsuarioDto> listarUsuarios();
    
    @GetMapping("/usuarios/{id}")
    UsuarioDto obtenerUsuario(@PathVariable Integer id);
    
    @PostMapping("/usuarios/login")
    UsuarioDto login(@RequestParam String correo, @RequestParam String contrasena);
}

