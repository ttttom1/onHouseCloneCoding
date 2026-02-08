package cloneCoding.onHouse.account.domain.user;

import lombok.*;

import javax.persistence.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    Long id;

    @Column(nullable = false, length = 100, unique = true)
    private String email;

    @Column(nullable = false, length = 100, unique = true)
    private String password;

    @Column(nullable = false, length = 30)
    private String nickname;

    @Column(nullable = false, length = 50)
    private String phone;

    @Column(length = 1000)
    private String refreshToken;

    @Column(nullable = false, length = 32)
    private String name;

    @Column(length = 512)
    private String picture;

    @Builder
    public User(Long id, String email, String password, String nickname, String phone, String refreshToken, String name, String picture) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.nickname = nickname;
        this.phone = phone;
        this.refreshToken = refreshToken;
        this.name = name;
        this.picture = picture;
    }

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public void updateNickname(String nickname) {
        this.nickname = nickname;
    }

    public void updateUser(String emainl, String password) {
        this.email = email;
        this.password = password;
    }

    public void destroyToken() {
        this.refreshToken = null;
    }
}
