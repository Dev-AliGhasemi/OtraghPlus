package ir.mrmoshkel.common.infrastructure.persistence.user.entity;

import ir.mrmoshkel.common.infrastructure.contract.persistence.BaseJpaEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "uk_users_username", columnNames = "username")
})
@Entity
@Getter
@Setter
@NoArgsConstructor
public class UserEntity extends BaseJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false)
    @NotBlank(message = "First name can't be blank")
    private String firstName;
    @Column(name = "last_name", nullable = false)
    @NotBlank(message = "last name can't be blank")
    private String lastName;
    @Column(nullable = false, unique = true, length = 64, updatable = false)
    @NotBlank(message = "Username can't be blank")
    @Pattern(
            regexp = "^[a-zA-Z0-9._-]+$",
            message = "Username can only contain letters, numbers, dots, underscores and hyphens"
    )
    @Size(min = 3, max = 64, message = "Username must be between 3 and 64 characters")
    private String username;
    @Column(nullable = false)
    @NotBlank(message = "Password can't be blank")
    private String password;
    @Column
    @Email
    private String email;
    @Column
    @Pattern(
            regexp = "^(?:09|\\+989)\\d{9}$",
            message = "Invalid phone number"
    )
    private String phoneNumber;
    @Column
    private boolean locked = false;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "locked_by")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private UserEntity lockedBy;
    @Column
    @PastOrPresent
    private Instant lockedAt;
    @Column
    private boolean enabled = true;
    @NotBlank(message = "Role can't be empty")
    @Enumerated(EnumType.STRING)
    private Role role = Role.GUEST;

}
