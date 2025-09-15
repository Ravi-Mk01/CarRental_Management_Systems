
package com.service;

import com.dao.CustomerDAO;
import com.model.Customer;

public class CustomerService {
    private final CustomerDAO dao = new CustomerDAO();

    public boolean addCustomer(String name, String phone, String email, String password) {
        if (dao.existsByEmail(email)) return false;
        return dao.addCustomer(new Customer(name, phone, email, password));
    }
}
