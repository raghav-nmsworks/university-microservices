package org.learning.addressservice.repository;

import org.learning.addressservice.entity.Address;
import org.learning.addressservice.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {

}
