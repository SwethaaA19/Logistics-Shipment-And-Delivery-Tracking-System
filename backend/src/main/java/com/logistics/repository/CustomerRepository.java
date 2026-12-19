
package com.logistics.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByCustomerCode(String customerCode);

}
