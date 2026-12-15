package ir.mrmoshkel.common.infrastructure.endpoint.user.v1;

import ir.mrmoshkel.common.infrastructure.endpoint.user.v1.dto.UserDto;
import ir.mrmoshkel.common.infrastructure.endpoint.user.v1.mapper.UserMapper;
import ir.mrmoshkel.common.infrastructure.persistence.user.repo.UserRepository;
import ir.mrmoshkel.common.infrastructure.validation.OnCreate;
import ir.mrmoshkel.common.infrastructure.validation.OnUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public/api/v1/user")
@RequiredArgsConstructor
public class UserV1Controller {

    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<Long> registerUser(@Validated(OnCreate.class) @RequestBody UserDto userDto) {
        return ResponseEntity.ok(userRepository.save(userMapper.toUserEntity(userDto)).getId());
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Long> updateUser(@Validated(OnUpdate.class) @RequestBody UserDto userDto, @PathVariable("userId") Long userId) {
        return ResponseEntity.ok(userRepository.(userMapper.toUserEntity(userDto)).getId());
    }
}
