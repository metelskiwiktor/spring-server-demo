package pl.wiktor.springserverdemo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        User user = users.stream()
                .filter(u -> u.id().equals(id))
                .findFirst()
                .orElse(null);
        
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(user);
    }

    @PostMapping("/users")
    public ResponseEntity<User> saveUser(@RequestBody CreateUserRequest request) {
        User user = new User(nextId++, request.name(), request.email());
        users.add(user);
        
        URI location = URI.create("/api/users/" + user.id());
        return ResponseEntity.created(location).body(user);
    }
}