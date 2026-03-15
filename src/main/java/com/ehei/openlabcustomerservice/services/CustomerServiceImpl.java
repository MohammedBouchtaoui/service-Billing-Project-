package com.ehei.openlabcustomerservice.services;

import com.ehei.openlabcustomerservice.dto.CustomerRequestDTO;
import com.ehei.openlabcustomerservice.dto.CustomerResponseDTO;
import com.ehei.openlabcustomerservice.entities.Customer;
import com.ehei.openlabcustomerservice.mappers.CustomerMapper;
import com.ehei.openlabcustomerservice.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CustomerServiceImpl  implements CustomerService {


    private CustomerRepository customerRepository;
    private CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerRepository customerRepository,CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerResponseDTO save(CustomerRequestDTO customerRequestDTO) {
          Customer savecustomer = customerMapper.customerRequestDTOtoCustomer(customerRequestDTO);





         CustomerResponseDTO cusResDTO =customerMapper.customerToCustomerResponseDTO(savecustomer);

          return  cusResDTO ;
    }

    @Override
    public CustomerResponseDTO getCustomer(String id) {
        return null;
    }

    @Override
    public CustomerResponseDTO update(CustomerRequestDTO customerRequestDTO) {
        return null;
    }

    @Override
    public List<CustomerResponseDTO> listCutomers() {
        return List.of();
    }
}
