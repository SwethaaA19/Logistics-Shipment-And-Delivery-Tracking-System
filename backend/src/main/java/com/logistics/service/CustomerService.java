package com.logistics.service;

import com.logistics.exception.ResourceNotFoundException;

import com.logistics.repository.ShipmentRepository;
import java.util.List;

import org.springframework.stereotype.Service;

import com.logistics.entity.Customer;
import com.logistics.repository.CustomerRepository;

@Service
public class CustomerService {

    private final ShipmentRepository shipmentRepository;
	private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository, ShipmentRepository shipmentRepository) {
        this.customerRepository = customerRepository;
		this.shipmentRepository = shipmentRepository;
    }

    // Get all customers
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
    }

    // Create customer
    public Customer createCustomer(Customer customer) {

        if (customerRepository.existsByCustomerCode(customer.getCustomerCode())) {
            throw new IllegalArgumentException("Customer code already exists.");
        }

        return customerRepository.save(customer);
    }

    // Update customer
    public Customer updateCustomer(Long id, Customer updatedCustomer) {

        Customer existingCustomer = getCustomerById(id);

        if (customerRepository.existsByCustomerCode(updatedCustomer.getCustomerCode())
                && !existingCustomer.getCustomerCode().equals(updatedCustomer.getCustomerCode())) {
            throw new IllegalArgumentException("Customer code already exists.");
        }

        existingCustomer.setCustomerCode(updatedCustomer.getCustomerCode());
        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setPhone(updatedCustomer.getPhone());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setCustomerType(updatedCustomer.getCustomerType());

        return customerRepository.save(existingCustomer);
    }

    // Delete customer
    public void deleteCustomer(Long id) {

    	getCustomerById(id);

    	if (shipmentRepository.existsByCustomer_CustomerId(id)) {
    		throw new IllegalStateException(
    				"Cannot delete customer because shipments are associated with this customer.");
    	}

    	customerRepository.deleteById(id);
    }

}
