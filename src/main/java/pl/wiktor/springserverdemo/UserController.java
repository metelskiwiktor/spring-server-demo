package pl.wiktor.springserverdemo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        // Przykładowy użytkownik (w rzeczywistości z bazy danych)
        User user = new User(id, "Jan Kowalski", "jan@example.com");
        return ResponseEntity.ok(user);
    }
}