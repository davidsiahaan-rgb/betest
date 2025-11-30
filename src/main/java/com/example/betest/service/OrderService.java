package com.example.betest.service;

import com.example.betest.dto.OrderRequest;
import com.example.betest.dto.OrderResponse;
import com.example.betest.entity.Item;
import com.example.betest.entity.Order;
import com.example.betest.repository.ItemRepo;
import com.example.betest.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private ItemRepo itemRepo;

    public String newOrder(OrderRequest request){
        Item item = checkItem(request.getItem());
        if (item.getStock() == null) {
            return "Check Item Stock";
        } else if (request.getQuantity() > item.getStock()){
            return "Insufficient Stock";
        } else {
            Order order = orderRepo.save(new Order(request.getQuantity(),
                    request.getQuantity()*item.getPrice(), item));
            item.setStock(item.getStock() - order.getQuantity());
            itemRepo.save(item);
            return "saved with ID=" + order.getId();
        }
    }

    public List<OrderResponse> getAllOrder(){
        List<OrderResponse> allResponse = new ArrayList<>();
        List<Order> allOrder = orderRepo.findAll();
        for (Order order : allOrder) {
            OrderResponse response = new OrderResponse(order.getId(), order.getItem().getId(),
                    order.getQuantity(), order.getPrice());
            allResponse.add(response);
        }
        return allResponse;
    }

    public Page<Order> getOrders(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return orderRepo.findAll(pageable);
    }

    public OrderResponse getOrder(Long id){
        try {
            Order order = orderRepo.findById(id).get();
            return new OrderResponse(order.getId(), order.getItem().getId(), order.getQuantity(),
                    order.getPrice());
        } catch (Exception e){
            return null;
        }
    }

    public String updateOrder(Long id, OrderRequest request){
     try {
         Order order = orderRepo.findById(id).get();
         Item item = checkItem(request.getItem());
         Long oldStock = item.getStock() + order.getQuantity();
         if (request.getQuantity() > oldStock){
             return "Insufficient Stock";
         } else {
             order.setQuantity(request.getQuantity());
             order.setPrice(request.getQuantity()*item.getPrice());
             orderRepo.save(order);
             item.setStock(oldStock - request.getQuantity());
             itemRepo.save(item);

             return "Update Successful";
         }
     } catch (Exception e){
         return "There is no Such Item";
     }
    }

    public void deleteOrder(Long id){
        orderRepo.deleteById(id);
    }

    private Item checkItem(Long id){
        return itemRepo.findById(id).get();
    }
}
