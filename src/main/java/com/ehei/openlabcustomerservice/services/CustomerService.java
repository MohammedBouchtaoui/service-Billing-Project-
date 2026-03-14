package com.ehei.openlabcustomerservice.services;

import com.ehei.openlabcustomerservice.dto.CustomerRequestDTO;
import com.ehei.openlabcustomerservice.dto.CustomerResponseDTO;
import com.ehei.openlabcustomerservice.entities.Customer;

import java.util.List;

public interface CustomerService {


     CustomerResponseDTO  save(CustomerRequestDTO customerRequestDTO);
     CustomerResponseDTO  getCustomer(String id);
     CustomerResponseDTO  update( CustomerRequestDTO customerRequestDTO);
     List<CustomerResponseDTO> listCutomers();

}
