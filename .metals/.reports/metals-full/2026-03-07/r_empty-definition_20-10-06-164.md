error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/entity/OrderItem.java:java/lang/Double#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/entity/OrderItem.java
empty definition using pc, found symbol in pc: java/lang/Double#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 625
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/entity/OrderItem.java
text:
```scala
package com.hostel.foodorder.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // owning order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    // referenced food item
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "food_item_id")
    private FoodItem foodItem;

    @NotNull
    private Integer quantity;

    @NotNull
    private Doubl@@e price; // price for this line = foodItem.price * quantity

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Double#