package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public class PurchaseOrderService {
    @Autowired
    private PurchaseOrderRepo repo;

    public PurchaseOrder createPurchaseOrder(PurchaseOrder c)
    {
        return repo.save(c);
    }
    
    public List<PurchaseOrder> getPurchaseOrders()
    {
        return repo.findAll();
    }

    public PurchaseOrder getPurchaseOrderById(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    
    public PurchaseOrder put(Long id,PurchaseOrder c)
    {
        PurchaseOrder s=repo.findById(id).orElse(null);
        if(s!=null){
            s.setOrderDate(c.getOrderDate());
            s.setOrderNumber(c.getOrderNumber());
            s.setStatus(c.getStatus());
            s.setSupplier(c.getSupplier());
            return repo.save(s);
        }
        return null;
    }
}
