package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;

@Service
public class PurchaseOrderItemService {
    @Autowired
    private PurchaseOrderItemRepo repo;

    public PurchaseOrderItem createPurchaseOrderItem(PurchaseOrderItem c)
    {
        return repo.save(c);
    }
    
    public List<PurchaseOrderItem> getPurchaseOrderItems()
    {
        return repo.findAll();
    }

    public List<PurchaseOrderItem> getPurchaseOrderItemById(Long id)
    {
        return repo.findByPurchaseOrder_PurchaseOrderId(id);
    }
    
    public PurchaseOrderItem put(Long id,PurchaseOrderItem c)
    {
        PurchaseOrderItem s=repo.findById(id).orElse(null);
        if(s!=null){
            s.setProduct(c.getProduct());
            s.setPurchaseOrder(c.getPurchaseOrder());
            s.setPurchaseOrderItemId(c.getPurchaseOrderItemId());
            s.setQuantity(c.getQuantity());
            s.setUnitPrice(c.getUnitPrice());
            return repo.save(s);
        }
        return null;
    }
}
