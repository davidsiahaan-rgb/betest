package com.example.betest.service;

import com.example.betest.dto.InventoryRequest;
import com.example.betest.dto.InventoryResponse;
import com.example.betest.entity.Inventory;
import com.example.betest.entity.Item;
import com.example.betest.repository.InventoryRepo;
import com.example.betest.repository.ItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {
    @Autowired
    private InventoryRepo inventoryRepo;

    @Autowired
    private ItemRepo itemRepo;

    public String newInventory(InventoryRequest request){
        try {
            String message = new String();
            Item item = itemRepo.findById(request.getItem()).get();
            Inventory  inventory = new Inventory();
            switch (request.getType()) {
                case 'T':
                    item.setStock(item.getStock() + request.getQuantity());
                    itemRepo.save(item);
                    inventory = inventoryRepo.save(new Inventory(request.getQuantity(),
                            request.getType(),item));
                    message = "saved with ID=" + inventory.getId().toString();
                    break;
                case 'W':
                    if (item.getStock() == null) {
                        message = "Check Item Stock";
                    } else {
                        item.setStock(item.getStock() - request.getQuantity());
                        itemRepo.save(item);
                        inventory = inventoryRepo.save(new Inventory(request.getQuantity(),
                                request.getType(),item));
                        message = "saved with ID=" + inventory.getId().toString();
                    }
                    break;
                default:
                    message = "Status Code is not appropriaate";
            }
            return message;
        } catch (Exception e){
            return "There is no Such Item";
        }
    }

    public List<InventoryResponse> getAllInventory(){
        List<InventoryResponse> allResponse = new ArrayList<>();
        List<Inventory> allInventory = inventoryRepo.findAll();
        for (Inventory inventory : allInventory) {
            InventoryResponse response = new InventoryResponse(inventory.getId(),
                    inventory.getItem().getId(), inventory.getQuantity(), inventory.getType());
            allResponse.add(response);
        }
        return allResponse;
    }

    public Page<Inventory> getInventories(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return inventoryRepo.findAll(pageable);
    }

    public InventoryResponse getInventory(Long id){
        try {
            Inventory inventory = inventoryRepo.findById(id).get();
            return new InventoryResponse(inventory.getId(), inventory.getItem().getId(),
                    inventory.getQuantity(), inventory.getType());
        } catch (Exception  e){
            return null;
        }
    }

    public void deleteInventory (Long id){
        inventoryRepo.deleteById(id);
    }

}
