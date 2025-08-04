package pl.wiktor.springserverdemo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.SecretKey;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {
    private final SecretKey jwtSecret = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private final long jwtExpiration = 86400000;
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

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody LoginRequest loginRequest) {
        // Znajdź użytkownika po name i email
        User user = users.stream()
                .filter(u -> u.name().equals(loginRequest.name()) &&
                        u.email().equals(loginRequest.email()))
                .findFirst()
                .orElse(null);

        if (user == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
        }

        // Generuj JWT token
        String token = Jwts.builder()
                .setSubject(user.email())
                .claim("userId", user.id())
                .claim("name", user.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(jwtSecret)
                .compact();

        Map<String, String> response = Map.of("token", token, "message", "Login successful");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String authHeader) {
        try {
            // Usuń "Bearer " prefix
            String token = authHeader.replace("Bearer ", "");

            // Zweryfikuj i parsuj token
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(jwtSecret)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            Long userId = claims.get("userId", Long.class);

            // Znajdź użytkownika
            User user = users.stream()
                    .filter(u -> u.id().equals(userId))
                    .findFirst()
                    .orElse(null);

            if (user == null) {
                return ResponseEntity.status(404).build();
            }

            return ResponseEntity.ok(user);

        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }
}