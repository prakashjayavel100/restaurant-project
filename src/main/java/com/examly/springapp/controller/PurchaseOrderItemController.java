package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
import com.examly.springapp.service.PurchaseOrderItemService;
 
@RestController
@RequestMapping("/api/purchase-order-items")
public class PurchaseOrderItemController {
    @Autowired 
    private PurchaseOrderItemService service;
    
    @PostMapping
    public ResponseEntity<PurchaseOrderItem> createPurchaseOrderItem(@RequestBody PurchaseOrderItem supplier)
    {
        try{
            PurchaseOrderItem s = service.createPurchaseOrderItem(supplier);
            return new ResponseEntity<>(s,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItems()
    {
        List<PurchaseOrderItem> s=service.getPurchaseOrderItems();
        if(s.isEmpty()) return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        return new ResponseEntity<>(s,HttpStatus.OK);
    }

    @GetMapping("/order/{id}")
    public ResponseEntity<List<PurchaseOrderItem>> getPurchaseOrderItemById(@PathVariable Long id)
    {
        List<PurchaseOrderItem> s=service.getPurchaseOrderItemById(id);
        if(!s.isEmpty()) return new ResponseEntity<>(s,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<PurchaseOrderItem> put(@PathVariable Long id, @RequestBody PurchaseOrderItem c)
    {
        PurchaseOrderItem n = service.put(id,c);
        return ResponseEntity.ok(n);
    }

}
