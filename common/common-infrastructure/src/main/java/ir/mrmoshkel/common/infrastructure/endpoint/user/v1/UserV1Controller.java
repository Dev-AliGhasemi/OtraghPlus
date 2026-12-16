package ir.mrmoshkel.common.infrastructure.endpoint.user.v1;

import ir.mrmoshkel.common.infrastructure.endpoint.user.v1.dto.UserDto;
import ir.mrmoshkel.common.infrastructure.endpoint.user.v1.mapper.UserMapper;
import ir.mrmoshkel.common.infrastructure.persistence.user.repo.UserRepository;
import ir.mrmoshkel.common.infrastructure.validation.OnCreate;
import ir.mrmoshkel.common.infrastructure.validation.OnUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public/api/v1/user")
@RequiredArgsConstructor
//TODO This Layer does not respect to CQRS or Clean arch refactor this code.
public class UserV1Controller {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Long> registerUser(@Validated(OnCreate.class) @RequestBody UserDto userDto) {
        return ResponseEntity.ok(userRepository.save(userMapper.toUserEntity(userDto)).getId());
    }

    @PutMapping("/{userId}")
    @Transactional
    public ResponseEntity<Void> updateUser(@Validated(OnUpdate.class) @RequestBody UserDto userDto, @PathVariable("userId") Long userId) {
        return userRepository.findById(userId)
                .map(userEntity -> {
                    //UserEntity is managed and does not need to save
                    userMapper.updateUserEntity(userDto, userEntity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
