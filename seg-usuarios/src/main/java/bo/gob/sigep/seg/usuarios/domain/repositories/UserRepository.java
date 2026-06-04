package bo.gob.sigep.seg.usuarios.domain.repositories;

import bo.gob.sigep.seg.usuarios.domain.models.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
