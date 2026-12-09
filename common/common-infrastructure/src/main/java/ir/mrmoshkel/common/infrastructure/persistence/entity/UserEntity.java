package ir.mrmoshkel.common.infrastructure.persistence.entity;

import ir.mrmoshkel.common.infrastructure.contract.persistence.BaseJpaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    @Column(nullable = false, unique = true)
    private String password;
    @Column
    private String email;
    @Column
    private String phoneNumber;
}
