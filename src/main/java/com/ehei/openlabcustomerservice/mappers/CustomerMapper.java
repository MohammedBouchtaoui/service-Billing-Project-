package com.ehei.openlabcustomerservice.mappers;

import ch.qos.logback.core.model.ComponentModel;
import com.ehei.openlabcustomerservice.dto.CustomerRequestDTO;
import com.ehei.openlabcustomerservice.dto.CustomerResponseDTO;
import com.ehei.openlabcustomerservice.entities.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring ")
public interface CustomerMapper {
    CustomerResponseDTO customerToCustomerResponseDTO(Customer customer);
    Customer  customerRequestDTOtoCustomer(CustomerRequestDTO customerRequestDTO);
}
