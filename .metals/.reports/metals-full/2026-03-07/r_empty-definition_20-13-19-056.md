error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/UserService.java:_empty_/UserRepository#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/UserService.java
empty definition using pc, found symbol in pc: _empty_/UserRepository#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 460
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/UserService.java
text:
```scala
package com.hostel.foodorder.service;

import com.hostel.foodorder.entity.User;
import com.hostel.foodorder.exception.ResourceNotFoundException;
import com.hostel.foodorder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserReposito@@ry userRepository) { this.userRepository = userRepository; }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/UserRepository#