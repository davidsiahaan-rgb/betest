package com.example.betest.restcontroller;

import com.example.betest.dto.OrderRequest;
import com.example.betest.dto.OrderResponse;
import com.example.betest.entity.Order;
import com.example.betest.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService service;

    @GetMapping("/all")
    public List<OrderResponse> getAllOrders (){
        return service.getAllOrder();
    }

    @PostMapping
    ResponseEntity<Object> create(@Valid @RequestBody OrderRequest request, BindingResult bindingResult){
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(err -> errors.put(err.getField(),
                    err.getDefaultMessage()));
            return ResponseEntity.status(400).body(errors);
        } else {
            String response = service.newOrder(request);
            if (response.contains("saved")){
                return ResponseEntity.status(200).body("Update Succesful, " + response);
            } else {
                return ResponseEntity.status(500).body("Update Failed, " + response);
            }
        }
    }

    @GetMapping
    public ResponseEntity<Object> list(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "8") int size) {
        Page<Order> result = service.getOrders(page, size);
        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findOrder(@PathVariable Long id){
        OrderResponse response = service.getOrder(id);
        return response != null?
                ResponseEntity.status(200).body(response):
                ResponseEntity.status(500).body("There is no such thing");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @Valid @RequestBody OrderRequest request,
                                         BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errors = new HashMap<>();

            bindingResult.getFieldErrors().forEach(err -> errors.put(err.getField(),
                    err.getDefaultMessage()));
            return ResponseEntity.status(400).body(errors);
        } else {
            String response = service.updateOrder(id, request);
            return response.contains("Successful")?
                    ResponseEntity.status(200).body(response):ResponseEntity.status(500).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteOrder(id);
    }
}
