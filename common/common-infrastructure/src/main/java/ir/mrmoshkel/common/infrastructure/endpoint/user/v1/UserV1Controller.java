package ir.mrmoshkel.common.infrastructure.endpoint.user.v1;

import ir.mrmoshkel.common.core.user.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public/api/v1/user")
public class UserV1Controller {

    @PostMapping
    public ResponseEntity<Void> registerUser(@RequestBody User user) {
        return ResponseEntity.ok().build();
    }

}
