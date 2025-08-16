package com.hrd.spring_data_jpa_homework.service.imlementation;

import com.hrd.spring_data_jpa_homework.base.Pagination;
import com.hrd.spring_data_jpa_homework.base.PaginationResponseAPI;
import com.hrd.spring_data_jpa_homework.entity.Customer;
import com.hrd.spring_data_jpa_homework.entity.CustomerAccount;
import com.hrd.spring_data_jpa_homework.enumeration.CustomerProperty;
import com.hrd.spring_data_jpa_homework.exception.NotFoundException;
import com.hrd.spring_data_jpa_homework.exception.UsernameAlreadyExistsException;
import com.hrd.spring_data_jpa_homework.repository.CustomerAccountRepository;
import com.hrd.spring_data_jpa_homework.repository.CustomerRepository;
import com.hrd.spring_data_jpa_homework.request.CustomerRequest;
import com.hrd.spring_data_jpa_homework.response.CustomerResponse;
import com.hrd.spring_data_jpa_homework.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomerServiceImplementation implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerAccountRepository customerAccountRepository;

    @Override
    public CustomerResponse addCustomer(CustomerRequest request) {
        if (customerAccountRepository.existsByUsername(request.username())) {
            throw new UsernameAlreadyExistsException("Username is already taken");
        }
        Customer customer = request.toCustomerEntity();
        customer.setCustomerAccount(request.toCustomerAccountEntity(customer));
        return CustomerResponse.toCustomerResponse(customerRepository.save(customer));
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return CustomerResponse.toCustomerResponse(customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer with id " + id + " not found")));
    }

    @Override
    public PaginationResponseAPI<CustomerResponse> getAllCustomers(Integer page, Integer size, CustomerProperty customerProperty, Sort.Direction direction) {
        Page<Customer> list = customerRepository.findAll(PageRequest.of(page - 1, size, direction, customerProperty.getValue()));
        return PaginationResponseAPI.<CustomerResponse>builder()
                .items(list.getContent().stream().map(CustomerResponse::toCustomerResponse).toList())
                .pagination(Pagination.builder()
                        .totalElements(list.getTotalElements())
                        .currentPage(page)
                        .pageSize(size)
                        .totalPages(list.getTotalPages()).build()).build();
    }

    @Override
    public CustomerResponse updateCustomerById(Long id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer with id " + id + " not found"));
        if(!customer.getCustomerAccount().getUsername().equals(request.username())) {
            if (customerAccountRepository.existsByUsername(request.username())) {
                throw new UsernameAlreadyExistsException("Username is already taken");
            }
        }
        customer.setName(request.name());
        customer.setAddress(request.address());
        customer.setPhoneNumber(request.phoneNumber());
        customer.getCustomerAccount().setUsername(request.username());
        customer.getCustomerAccount().setPassword(request.password());
        customerRepository.save(customer);
        return CustomerResponse.toCustomerResponse(customer);
    }

    @Override
    public void deleteCustomerById(Long id) {
        customerRepository.delete(customerRepository.findById(id).orElseThrow(() -> new NotFoundException("Customer with id " + id + " not found")));
    }
}
