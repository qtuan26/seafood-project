package com.qtuan.seafood.services;

import com.qtuan.seafood.dtos.requests.AddAddressRequest;
import com.qtuan.seafood.dtos.requests.UpdateAddressRequest;
import com.qtuan.seafood.dtos.responses.AddressResponse;

import java.util.List;

public interface AddressService {
    AddressResponse addAddress(AddAddressRequest addAddressRequest);

    void setDefaultAddress(String userId, String newDefaultAddressId);

    List<AddressResponse> getAddressUserLogin();

    void deleteAddress(String id);

    AddressResponse updateAddress(String id, UpdateAddressRequest updateAddressRequest);
}
