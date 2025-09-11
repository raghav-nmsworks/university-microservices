package org.learning.addressservice.service;

import org.learning.addressservice.entity.Address;
import org.learning.addressservice.repository.AddressRepository;
import org.learning.addressservice.request.CreateAddressRequest;
import org.learning.addressservice.response.AddressResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {
    Logger logger = LoggerFactory.getLogger(AddressService.class);
    @Autowired
    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public AddressResponse createAddress(CreateAddressRequest createAddressRequest) {
        Address address = new Address();
        address.setStreet(createAddressRequest.getStreet());
        address.setCity(createAddressRequest.getCity());
        addressRepository.save(address);
        return new AddressResponse(address);
    }

    public AddressResponse getAddressById(Long id) {
        logger.info("Fetching address by id: {}", id);
        Optional<Address> address = addressRepository.findById(id);
        return new AddressResponse(address.get());
    }
}
