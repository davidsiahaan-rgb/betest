package com.example.betest.service;

import com.example.betest.dto.ItemRequest;
import com.example.betest.dto.ItemResponse;
import com.example.betest.dto.ItemStock;
import com.example.betest.entity.Item;
import com.example.betest.repository.ItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepo itemRepository;

    public Long saveItem(ItemRequest request){
        Item newItem = itemRepository.save(new Item(request.getName(), request.getPrice()));
        return newItem.getId();
    }

    public List<ItemResponse> getAllItem(){
        List<ItemResponse> allResponse = new ArrayList<>();
        List<Item> allItem = itemRepository.findAll();
        for (Item item : allItem) {
            ItemResponse response = new ItemResponse(item.getId(), item.getName(), item.getPrice());
            allResponse.add(response);
        }
        return allResponse;
    }

    public Page<Item> getItems(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return itemRepository.findAll(pageable);
    }

    public ItemResponse getItem(Long id){
        try {
            Item item = itemRepository.findById(id).get();
            return new ItemResponse(item.getId(), item.getName(),item.getPrice());
        } catch (Exception e){
            return null;
        }
    }

    public ItemStock getItemWithStock(Long id){
        try {
            Item item = itemRepository.findById(id).get();
            return new ItemStock(item.getId(), item.getName(), item.getPrice(),item.getStock());
        } catch (Exception e){
            return null;
        }
    }

    public Boolean updateItem(Long id, ItemRequest request){
        try {
        Item needUpdate = itemRepository.findById(id).get();
            needUpdate.setName(request.getName());
            needUpdate.setPrice(request.getPrice());
            itemRepository.save(needUpdate);

            return true;
        } catch (Exception e){
            return false;
        }
    }

    public void deleteItem(Long id){
        itemRepository.deleteById(id);
    }
}
