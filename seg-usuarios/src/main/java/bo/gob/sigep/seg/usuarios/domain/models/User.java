package bo.gob.sigep.seg.usuarios.domain.models;

import bo.gob.sigep.seg.usuarios.domain.exception.DomainException;

public class User {
    private Long id;
    private String email;
    private String username;
    private boolean active;

    // Constructor privado, usamos factory methods
    private User(Long id, String email, String username, boolean active) {
        this.id = id;
        setEmail(email);  // Validación al setear
        setUsername(username);
        this.active = active;
    }

    // Factory method para crear nuevo usuario (sin ID aún)
    public static User createNewUser(String email, String username) {
        return new User(null, email, username, true);
    }

    // Factory method para reconstruir desde DB
    public static User reconstitute(Long id, String email, String username, boolean active) {
        return new User(id, email, username, active);
    }

    // Comportamiento de negocio
    public void deactivate() {
        if (!this.active) {
            throw new DomainException("User already inactive");
        }
        this.active = false;
    }

    public void changeEmail(String newEmail) {
        setEmail(newEmail);
    }

    // Getters
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public boolean isActive() { return active; }

    // Setters con validación (Modelo Rico)
    private void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new DomainException("Invalid email format: " + email);
        }
        this.email = email;
    }

    private void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new DomainException("Username cannot be empty");
        }
        if (username.length() < 3) {
            throw new DomainException("Username must have at least 3 characters");
        }
        this.username = username;
    }
}