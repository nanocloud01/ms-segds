package bo.gob.sigep.seg.usuarios.application.services;

import bo.gob.sigep.seg.usuarios.application.dto.CreateUserRequest;
import bo.gob.sigep.seg.usuarios.application.dto.UserResponse;
import bo.gob.sigep.seg.usuarios.domain.exception.DomainException;
import bo.gob.sigep.seg.usuarios.domain.models.User;
import bo.gob.sigep.seg.usuarios.domain.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        // 1. Validación de negocio que requiere estado del repositorio
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DomainException("Email already exists: " + request.getEmail());
        }

        // 2. El dominio crea el objeto (reglas de negocio internas se validan solas)
        User newUser = User.createNewUser(request.getEmail(), request.getUsername());

        // 3. Persistir
        User savedUser = userRepository.save(newUser);

        // 4. Retornar DTO (nunca la entidad de dominio directamente a la web)
        return new UserResponse(savedUser.getId(), savedUser.getEmail(), savedUser.getUsername(), savedUser.isActive());
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new DomainException("User not found with id: " + id));
        return new UserResponse(user.getId(), user.getEmail(), user.getUsername(), user.isActive());
    }
}
