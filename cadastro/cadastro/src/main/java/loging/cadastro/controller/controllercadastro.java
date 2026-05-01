package loging.cadastro.controller;

import jakarta.validation.Valid;
import loging.cadastro.dto.UserResponseDTO;
import loging.cadastro.dto.UserRequestDTO;
import loging.cadastro.service.cadastroservice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class controllercadastro {

    private final cadastroservice userService;

    public controllercadastro(cadastroservice userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> register(
            @Valid @RequestBody UserRequestDTO requestdto) {

        UserResponseDTO response = userService.register(requestdto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> listAll() {
        return ResponseEntity.ok(userService.listAll());
    }
}