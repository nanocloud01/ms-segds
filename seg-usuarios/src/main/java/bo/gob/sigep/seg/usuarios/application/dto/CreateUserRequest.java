package bo.gob.sigep.seg.usuarios.application.dto;

public class CreateUserRequest {
    private String email;
    private String username;

    // Constructor, getters y setters
    public CreateUserRequest() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
