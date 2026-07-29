package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Address;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AddressService {

    Address saveAddress(Address address);

    List<Address> getAllAddresses();

    Page<Address> getAddresses(Pageable pageable);

    Address getAddressById(Long id);

    Address updateAddress(Long id, Address address);

    void deleteAddress(Long id);
}