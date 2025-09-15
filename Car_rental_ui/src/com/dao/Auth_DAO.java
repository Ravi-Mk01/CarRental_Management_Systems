
package com.dao;

import com.model.Customer;

public class Auth_DAO {
    // Admin fixed credentials (as per console code)
    private static final String ADMIN_USER = "Ravi";
    private static final String ADMIN_PASS = "143143";

    private final CustomerDAO customerDAO = new CustomerDAO();

    public boolean adminLogin(String username, String password) {
        return ADMIN_USER.equals(username) && ADMIN_PASS.equals(password);
    }

    public Customer customerLogin(String email, String password) {
        return customerDAO.getByEmailPassword(email, password);
    }
}
