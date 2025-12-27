package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;


@Service
public class SupplierService {
    @Autowired
    private SupplierRepo repo;
    public Supplier createSupplier(Supplier supplier)
    {
        return repo.save(supplier);
    }
    
    public List<Supplier> getSuppliers()
    {
        return repo.findAll();
    }

    public Supplier getSupplierById(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    
    public Supplier put(Long id,Supplier c)
    {
        Supplier s=repo.findById(id).orElse(null);
        if(s!=null){
            s.setContactNumber(c.getContactNumber());
            s.setSupplierName(c.getSupplierName());
            return repo.save(s);
        }
        return null;
    }
}
