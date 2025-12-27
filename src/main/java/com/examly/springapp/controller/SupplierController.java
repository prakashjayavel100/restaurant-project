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

import com.examly.springapp.model.Supplier;
import com.examly.springapp.service.SupplierService;


@RestController
@RequestMapping("/api")
public class SupplierController {
    
    @Autowired
    private SupplierService service;

    @PostMapping("/suppliers")
    public ResponseEntity<Supplier> createSupplier(@RequestBody Supplier supplier)
    {
        try{
            Supplier s = service.createSupplier(supplier);
            return new ResponseEntity<>(s,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/suppliers")
    public ResponseEntity<List<Supplier>> getSuppliers()
    {
        List<Supplier> s=service.getSuppliers();
        if(s.isEmpty()) return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        return new ResponseEntity<>(s,HttpStatus.OK);
    }

    @GetMapping("/suppliers/{id}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable Long id)
    {
        Supplier s=service.getSupplierById(id);
        if(s!=null) return new ResponseEntity<>(s,HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @PutMapping("/suppliers/{id}")
    public ResponseEntity<Supplier> put(@PathVariable Long id, @RequestBody Supplier c)
    {
        Supplier n = service.put(id,c);
        return ResponseEntity.ok(n);
    }

 

    
    



}
