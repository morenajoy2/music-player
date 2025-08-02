import javax.persistence.*;

@Entity
@Table(name = "user")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "uid")
    private Long uid;

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "passwordConfirmed", nullable = false)
    private boolean passwordConfirmed;

    // Constructors
    public UserEntity(String username, String password, boolean passwordConfirmed) {
        super();
        this.username = username;
        this.password = password;
        this.passwordConfirmed = passwordConfirmed;
    }

    public UserEntity() {
        super();
    }

    // Getters and setters
    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isPasswordConfirmed() {
        return passwordConfirmed;
    }

    public void setPasswordConfirmed(boolean passwordConfirmed) {
        this.passwordConfirmed = passwordConfirmed;
    }
}
