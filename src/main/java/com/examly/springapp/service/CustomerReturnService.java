package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
import com.examly.springapp.repository.CustomerReturnRepo;
 
@Service
public class CustomerReturnService {
    @Autowired
    private CustomerReturnRepo repo;

    public CustomerReturn createCustomerReturn(CustomerReturn c)
    {
        return repo.save(c);
    }
    
    public List<CustomerReturn> getCustomerReturns()
    {
        return repo.findAll();
    }

    public CustomerReturn getCustomerReturnById(Long id)
    {
        return repo.findById(id).orElse(null);
    }
    
    public CustomerReturn put(Long id,CustomerReturn c)
    {
        CustomerReturn s=repo.findById(id).orElse(null);
        if(s!=null){
            s.setProduct(c.getProduct());
            s.setQuantity(c.getQuantity());
            s.setReason(c.getReason());
            s.setReturnDate(c.getReturnDate());
            return repo.save(s);
        }
        return null;
    }
}
