error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/OrderService.java:java/util/List#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/OrderService.java
empty definition using pc, found symbol in pc: java/util/List#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 3450
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/service/OrderService.java
text:
```scala
package com.hostel.foodorder.service;

import com.hostel.foodorder.dto.OrderItemRequest;
import com.hostel.foodorder.dto.OrderRequest;
import com.hostel.foodorder.entity.FoodItem;
import com.hostel.foodorder.entity.Order;
import com.hostel.foodorder.entity.OrderItem;
import com.hostel.foodorder.entity.User;
import com.hostel.foodorder.exception.BadRequestException;
import com.hostel.foodorder.exception.ResourceNotFoundException;
import com.hostel.foodorder.repository.FoodRepository;
import com.hostel.foodorder.repository.OrderItemRepository;
import com.hostel.foodorder.repository.OrderRepository;
import com.hostel.foodorder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final FoodRepository foodRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository,
                        FoodRepository foodRepository,
                        UserRepository userRepository,
                        OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.foodRepository = foodRepository;
        this.userRepository = userRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public Order placeOrder(OrderRequest request) {
        // validate user
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", request.getUserId()));

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BadRequestException("Order must contain at least one item");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus("PENDING");
        order.setTotalPrice(0.0);
        order = orderRepository.save(order); // persist early to get id for orderItems

        double total = 0.0;
        List<OrderItem> savedItems = new ArrayList<>();

        for (OrderItemRequest itemReq : request.getItems()) {
            FoodItem food = foodRepository.findById(itemReq.getFoodItemId())
                    .orElseThrow(() -> new ResourceNotFoundException("FoodItem", "id", itemReq.getFoodItemId()));

            if (Boolean.FALSE.equals(food.getAvailable())) {
                throw new BadRequestException("Food item not available: " + food.getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setFoodItem(food);
            orderItem.setQuantity(itemReq.getQuantity());
            double linePrice = food.getPrice() * itemReq.getQuantity();
            orderItem.setPrice(linePrice);

            orderItem = orderItemRepository.save(orderItem);
            savedItems.add(orderItem);
            total += linePrice;
        }

        order.setOrderItems(savedItems);
        order.setTotalPrice(total);

        // save final order
        return orderRepository.save(order);
    }

    public @@List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/List#