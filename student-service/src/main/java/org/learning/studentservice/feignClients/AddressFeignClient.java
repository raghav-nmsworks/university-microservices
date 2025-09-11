package org.learning.studentservice.feignClients;

import org.learning.studentservice.response.AddressResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "${address.service.url}", value = "address-feign-client", path = "/api/address")
//@FeignClient(value = "address-service", path = "/api/address")
// path is optional, we can provide complete url in properties
@FeignClient(value = "api-gateway")
public interface AddressFeignClient {
    @GetMapping("/address-service/api/address/getById/{id}")
    AddressResponse getById(@PathVariable long id);
}