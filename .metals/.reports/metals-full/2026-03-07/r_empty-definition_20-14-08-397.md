error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/AuthController.java:_empty_/AuthService#registerUser#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/AuthController.java
empty definition using pc, found symbol in pc: _empty_/AuthService#registerUser#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 842
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/controller/AuthController.java
text:
```scala
package com.hostel.foodorder.controller;

import com.hostel.foodorder.dto.AuthResponse;
import com.hostel.foodorder.dto.LoginRequest;
import com.hostel.foodorder.dto.RegisterRequest;
import com.hostel.foodorder.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest req) {
        AuthResponse resp = authService.register@@User(req);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        AuthResponse resp = authService.loginUser(req);
        return ResponseEntity.ok(resp);
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/AuthService#registerUser#