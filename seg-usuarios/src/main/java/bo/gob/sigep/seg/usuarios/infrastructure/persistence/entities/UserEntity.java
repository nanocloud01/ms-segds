package bo.gob.sigep.seg.usuarios.infrastructure.persistence.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "users", schema = "compac")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String username;
    private boolean active;

    // Constructor por defecto para JPA
    public UserEntity() {}

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
