package com.example.betest.restcontroller;

import com.example.betest.dto.ItemRequest;
import com.example.betest.dto.ItemResponse;
import com.example.betest.dto.ItemStock;
import com.example.betest.entity.Item;
import com.example.betest.service.ItemService;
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
@RequestMapping("/item")
public class ItemController {
    @Autowired
    private ItemService service;

    @GetMapping("/all")
    public List<ItemResponse> getAllItems (){return service.getAllItem();}

    @GetMapping
    public ResponseEntity<Page<Item>> list(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "8") int size) {
        Page<Item> result = service.getItems(page, size);
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<Object> create(@Valid @RequestBody ItemRequest request,
                                         BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errors = new HashMap<>();

            bindingResult.getFieldErrors().forEach(err -> errors.put(err.getField(),
                    err.getDefaultMessage()));
            return ResponseEntity.status(400).body(errors);
        } else {
            Long responseId = service.saveItem(request);
            return ResponseEntity.status(200).body("saved with ID=" + responseId.toString());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> findItem(@PathVariable Long id){
        ItemResponse response = service.getItem(id);
        return response != null?
                ResponseEntity.status(200).body(response):
                ResponseEntity.status(500).body("There is no such thing");
    }

    @GetMapping("/{id}/display")
    public ResponseEntity<Object> getStock(@PathVariable Long id){
        ItemStock response = service.getItemWithStock(id);
        return response != null?
                ResponseEntity.status(200).body(response):
                ResponseEntity.status(500).body("There is no such thing");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @Valid @RequestBody ItemRequest request,
                                         BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errors = new HashMap<>();

            bindingResult.getFieldErrors().forEach(err -> errors.put(err.getField(),
                    err.getDefaultMessage()));
            return ResponseEntity.status(400).body(errors);
    } else {
            return service.updateItem(id,request)?
                    ResponseEntity.status(200).body("Update successfull"):
                    ResponseEntity.status(500).body("There is no such thing");
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteItem(id);
    }
}
