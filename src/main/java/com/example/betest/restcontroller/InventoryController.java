package com.example.betest.restcontroller;

import com.example.betest.dto.InventoryRequest;
import com.example.betest.dto.InventoryResponse;
import com.example.betest.entity.Inventory;
import com.example.betest.service.InventoryService;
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
@RequestMapping("/inventory")
public class InventoryController {
    @Autowired
    private InventoryService service;

    @GetMapping("/all")
    public List<InventoryResponse> getAllInventories(){
        return service.getAllInventory();
    }

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody InventoryRequest request,
                                         BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(err -> errors.put(err.getField(),
                    err.getDefaultMessage()));
            return ResponseEntity.status(400).body(errors);
        } else {
            String response = service.newInventory(request);
            if (response.contains("saved")){
                return ResponseEntity.status(200).body("Update Succesful, " + response);
            } else {
                return ResponseEntity.status(500).body("Update Failed, " + response);
            }
        }
    }

    @GetMapping
    public ResponseEntity<Page<Inventory>> list(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "8") int size){
        Page<Inventory> result = service.getInventories(page, size);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findInventory (@PathVariable Long id){
        InventoryResponse response = service.getInventory(id);
        return response != null?
                ResponseEntity.status(200).body(response):
                ResponseEntity.status(500).body("There is no such thing");
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteInventory(id);
    }

}
