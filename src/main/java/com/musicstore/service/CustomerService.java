package com.musicstore.service;

import com.musicstore.dto.CustomerDto;
import com.musicstore.entity.Customer;
import com.musicstore.entity.Employee;
import com.musicstore.repository.CustomerRepository;
import com.musicstore.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;

    public List<CustomerDto> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        return convertToDto(customer);
    }

    public CustomerDto getCustomerByEmail(String email) {
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found with email: " + email));
        return convertToDto(customer);
    }

    public List<CustomerDto> getCustomersByCountry(String country) {
        return customerRepository.findByCountry(country).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CustomerDto createCustomer(CustomerDto customerDto) {
        Customer customer = Customer.builder()
                .firstName(customerDto.getFirstName())
                .lastName(customerDto.getLastName())
                .company(customerDto.getCompany())
                .address(customerDto.getAddress())
                .city(customerDto.getCity())
                .state(customerDto.getState())
                .country(customerDto.getCountry())
                .postalCode(customerDto.getPostalCode())
                .phone(customerDto.getPhone())
                .fax(customerDto.getFax())
                .email(customerDto.getEmail())
                .build();

        if (customerDto.getSupportRepId() != null) {
            Employee supportRep = employeeRepository.findById(customerDto.getSupportRepId())
                    .orElseThrow(() -> new RuntimeException("Employee not found with id: " + customerDto.getSupportRepId()));
            customer.setSupportRep(supportRep);
        }

        Customer savedCustomer = customerRepository.save(customer);
        return convertToDto(savedCustomer);
    }

    @Transactional
    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer.setCompany(customerDto.getCompany());
        customer.setAddress(customerDto.getAddress());
        customer.setCity(customerDto.getCity());
        customer.setState(customerDto.getState());
        customer.setCountry(customerDto.getCountry());
        customer.setPostalCode(customerDto.getPostalCode());
        customer.setPhone(customerDto.getPhone());
        customer.setFax(customerDto.getFax());
        customer.setEmail(customerDto.getEmail());

        if (customerDto.getSupportRepId() != null) {
            Employee supportRep = employeeRepository.findById(customerDto.getSupportRepId())
                    .orElseThrow(() -> new RuntimeException("Employee not found with id: " + customerDto.getSupportRepId()));
            customer.setSupportRep(supportRep);
        }

        Customer updatedCustomer = customerRepository.save(customer);
        return convertToDto(updatedCustomer);
    }

    @Transactional
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    private CustomerDto convertToDto(Customer customer) {
        CustomerDto.CustomerDtoBuilder builder = CustomerDto.builder()
                .customerId(customer.getCustomerId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .company(customer.getCompany())
                .address(customer.getAddress())
                .city(customer.getCity())
                .state(customer.getState())
                .country(customer.getCountry())
                .postalCode(customer.getPostalCode())
                .phone(customer.getPhone())
                .fax(customer.getFax())
                .email(customer.getEmail());

        if (customer.getSupportRep() != null) {
            builder.supportRepId(customer.getSupportRep().getEmployeeId());
        }

        return builder.build();
    }
}
