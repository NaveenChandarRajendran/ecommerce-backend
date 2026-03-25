package com.ecommerce.app.mapper;

import com.ecommerce.app.dto.response.AddressResponse;
import com.ecommerce.app.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressResponse toResponse(Address address) {
        if (address == null) return null;
        AddressResponse r = new AddressResponse();
        r.setId(address.getId());
        r.setFullName(address.getFullName());
        r.setStreet(address.getStreet());
        r.setCity(address.getCity());
        r.setState(address.getState());
        r.setZipCode(address.getZipCode());
        r.setCountry(address.getCountry());
        r.setPhone(address.getPhone());
        r.setDefault(address.isDefault());
        return r;
    }
}
