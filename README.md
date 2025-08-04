# Spring Tutorial - README

## 1. Spring Template (main)

Spring Framework to platforma programistyczna dla języka Java, która ułatwia tworzenie aplikacji korporacyjnych. Główne zalety:

- **Dependency Injection (DI)** - automatyczne zarządzanie zależnościami między komponentami
- **Inversion of Control (IoC)** - framework kontroluje cykl życia obiektów
- **Modularność** - możliwość używania tylko potrzebnych modułów
- **Uproszczenie kodu** - redukcja boilerplate code

Spring Boot dodatkowo zapewnia:
- Automatyczną konfigurację
- Wbudowany serwer aplikacji
- Starter dependencies dla łatwego zarządzania zależnościami

Podstawowy template Spring Boot zawiera minimalną konfigurację potrzebną do uruchomienia aplikacji.

## 2. Dodanie spring-web (2-spring-web)

Spring Web to moduł umożliwiający tworzenie aplikacji webowych i REST API. Główne komponenty:

- **Spring MVC** - framework do budowania aplikacji webowych
- **Embedded Tomcat** - wbudowany serwer aplikacji
- **Auto-configuration** - automatyczna konfiguracja serwera web

Po dodaniu zależności `spring-boot-starter-web`:
- Aplikacja automatycznie uruchamia serwer Tomcat
- Domyślnie nasłuchuje na porcie **8080**
- Gotowa do obsługi żądań HTTP (GET, POST, PUT, DELETE)
- Dostępna pod adresem `http://localhost:8080`

Serwer uruchamia się automatycznie wraz z aplikacją Spring Boot - nie trzeba dodatkowej konfiguracji.

<img src="img.png" alt="img" width="600">

## 3. Dodanie endpointu (3-first-endpoint)

**@GetMapping** to adnotacja służąca do mapowania żądań HTTP GET na metody kontrolera.

Podstawowe elementy:
- **@RestController** - klasa obsługująca żądania HTTP i zwracająca dane (JSON)
- **@GetMapping("/users")** - endpoint dostępny pod adresem GET `/users`
- **ResponseEntity** - wrapper pozwalający kontrolować status HTTP i nagłówki

Przykład prostego endpointu:
```java
@GetMapping("/users/{id}")
public ResponseEntity<User> getUser(@PathVariable Long id) {
    // logika pobierania użytkownika
    return ResponseEntity.ok(user);
}
```

Po uruchomieniu aplikacji endpoint jest dostępny pod adresem:
`GET http://localhost:8080/users/1`

## 4. Dodanie zasobu (4-add-resource)

**@PostMapping** służy do tworzenia nowych zasobów poprzez żądania HTTP POST.

Kluczowe elementy:
- **@PostMapping("/users")** - endpoint do tworzenia użytkownika
- **@RequestBody** - automatyczne mapowanie JSON z body żądania na obiekt Java
- **ResponseEntity.created()** - zwraca status 201 Created
- **Content-Type: application/json** - nagłówek określający format danych

Przykład endpointu:
```java
@PostMapping("/users")
public ResponseEntity<User> saveUser(@RequestBody User user) {
    // logika zapisywania użytkownika
    return ResponseEntity.created(location).body(savedUser);
}
```

Endpoint dostępny pod: `POST http://localhost:8080/users`
Body żądania zawiera dane użytkownika w formacie JSON.

## 5. Aktualizacja zasobu (5-update-resource)

**@PutMapping** i **@PatchMapping** służą do aktualizacji istniejących zasobów.

Różnice:
- **PUT** - pełna aktualizacja zasobu (zastąpienie całego obiektu)
- **PATCH** - częściowa aktualizacja (modyfikacja wybranych pól)

Parametry żądania:
- **@PathVariable** - parametr z URL (np. `/users/{id}`)
- **@RequestParam** - parametr z query string (np. `?name=Jan`)
- **@RequestBody** - dane z body żądania

Przykład endpointu:
```java
@PutMapping("/users/{id}")
public ResponseEntity<User> updateUser(@PathVariable Long id,
                                       @RequestBody User user) {
    // logika aktualizacji użytkownika
    return ResponseEntity.ok(updatedUser);
}
```

Endpoint dostępny pod: `PUT http://localhost:8080/users/1`

## 6. Nagłówki i autentykacja (6-request-header)

**@RequestHeader** pozwala na odczytywanie nagłówków HTTP przesyłanych w żądaniu.

Zastosowania:
- **Autentykacja** - token dostępu w nagłówku `Authorization`
- **Metadane** - informacje o kliencie, języku, typie treści
- **Śledzenie** - identyfikatory sesji, żądań

Przykłady użycia:
```java
@PostMapping("/login")
public ResponseEntity<String> loginUser(@RequestHeader("Authorization") String token) {
    // logika weryfikacji tokenu
    return ResponseEntity.ok("Login successful");
}

@GetMapping("/profile")
public ResponseEntity<User> getUserProfile(@RequestHeader("User-Token") String userToken) {
    // pobranie profilu na podstawie tokenu
    return ResponseEntity.ok(userProfile);
}
```

Nagłówki są przesyłane w każdym żądaniu HTTP i mogą zawierać dane uwierzytelniające lub dodatkowe informacje o żądaniu.