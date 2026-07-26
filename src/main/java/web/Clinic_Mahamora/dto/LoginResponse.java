package web.Clinic_Mahamora.dto;

public class LoginResponse {

    private Long id;
    private String nama;
    private String email;
    private String role;
    private String token;

    public LoginResponse() {
    }

    public LoginResponse(Long id, String nama, String email, String role, String token) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.role = role;
        this.token = token;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}