package ir.mrmoshkel.common.infrastructure.persistence.user.entity;

import ir.mrmoshkel.common.infrastructure.contract.persistence.BaseJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;

@Table(name = "users")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class UserEntity extends BaseJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(nullable = false, unique = true, length = 64, updatable = false)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column
    private String email;
    @Column
    private String phoneNumber;
    @Column
    private boolean locked = false;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "locked_by")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private UserEntity lockedBy;
    @Column
    private Instant lockedAt;
    @Column
    private boolean enabled = true;
    @Enumerated(EnumType.STRING)
    private Role role;

}
