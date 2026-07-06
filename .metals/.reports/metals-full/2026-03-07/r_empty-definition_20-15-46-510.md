error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/ResourceNotFoundException.java:java/lang/Object#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/ResourceNotFoundException.java
empty definition using pc, found symbol in pc: java/lang/Object#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 700
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/exception/ResourceNotFoundException.java
text:
```scala
package com.hostel.foodorder.exception;

public class ResourceNotFoundException extends RuntimeException {
    private final String resourceName;
    private final String fieldName;
    private final Object fieldValue;

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s not found with %s : '%s'", resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    // getters
    public String getResourceName() { return resourceName; }
    public String getFieldName() { return fieldName; }
    public Obj@@ect getFieldValue() { return fieldValue; }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Object#