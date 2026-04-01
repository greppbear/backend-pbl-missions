package starter.entity;

import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.AccessLevel;
import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    public AppUser(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
