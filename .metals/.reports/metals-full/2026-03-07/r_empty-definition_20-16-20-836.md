error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/GlobalExceptionHandler.java:_empty_/BadRequestException#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/GlobalExceptionHandler.java
empty definition using pc, found symbol in pc: _empty_/BadRequestException#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 698
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/GlobalExceptionHandler.java
text:
```scala
package com.hostel.foodorder.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex) {
        ApiError err = new ApiError(HttpStatus.NOT_FOUND.value(), "Not Found", ex.getMessage());
        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Bad@@RequestException.class)
    public ResponseEntity<ApiError> handleBadRequest(BadRequestException ex) {
        ApiError err = new ApiError(HttpStatus.BAD_REQUEST.value(), "Bad Request", ex.getMessage());
        return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));
        ApiError err = new ApiError(HttpStatus.BAD_REQUEST.value(), "Validation Failed", msg);
        return new ResponseEntity<>(err, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleAll(Exception ex, WebRequest req) {
        ApiError err = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error", ex.getMessage());
        return new ResponseEntity<>(err, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/BadRequestException#