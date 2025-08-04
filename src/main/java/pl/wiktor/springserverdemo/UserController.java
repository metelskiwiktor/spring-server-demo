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

    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody UpdateUserRequest request) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.id().equals(id)) {
                User updatedUser = new User(id, request.name(), request.email());
                users.set(i, updatedUser);
                return ResponseEntity.ok(updatedUser);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/users/{id}")
    public ResponseEntity<User> partialUpdateUser(@PathVariable Long id,
                                                  @RequestParam(required = false) String name,
                                                  @RequestParam(required = false) String email) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.id().equals(id)) {
                String newName = name != null ? name : user.name();
                String newEmail = email != null ? email : user.email();

                User updatedUser = new User(id, newName, newEmail);
                users.set(i, updatedUser);
                return ResponseEntity.ok(updatedUser);
            }
        }

        return ResponseEntity.notFound().build();
    }
}