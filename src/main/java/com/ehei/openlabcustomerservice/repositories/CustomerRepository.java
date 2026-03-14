package com.ehei.openlabcustomerservice.repositories;

import com.ehei.openlabcustomerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,String > {
}
