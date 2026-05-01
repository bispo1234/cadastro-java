package loging.cadastro.service;

import loging.cadastro.dto.UserResponseDTO;
import loging.cadastro.dto.UserRequestDTO;
import loging.cadastro.model.cadastromodel;
import loging.cadastro.repository.cadastrorepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class cadastroservice {

    private final cadastrorepository userRepository;

    public cadastroservice(cadastrorepository userRepository) {
        this.userRepository = userRepository;
    }


    public UserResponseDTO register(UserRequestDTO dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username já está em uso: " + dto.getUsername());
        }


        cadastromodel user = new cadastromodel();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());


        cadastromodel saved = userRepository.save(user);


        return new UserResponseDTO(saved.getId(), saved.getUsername());
    }


    public List<UserResponseDTO> listAll() {
        return userRepository.findAll().stream()
                .map(u -> new UserResponseDTO(u.getId(), u.getUsername()))
                .collect(Collectors.toList());
    }
}
