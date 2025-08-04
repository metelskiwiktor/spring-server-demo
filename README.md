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

