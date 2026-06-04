package bo.gob.sigep.seg.usuarios.application.dto;

public class UserResponse {
    private final Long id;
    private final String email;
    private final String username;
    private final boolean active;

    public UserResponse(Long id, String email, String username, boolean active) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.active = active;
    }

    // Solo getters (inmutable)
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public boolean isActive() { return active; }
}
