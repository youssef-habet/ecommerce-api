package com.marketplace.ecommerce_api.dto;

import com.marketplace.ecommerce_api.entity.Address;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDTO {
    public Address toEntity(){
        Address address = new Address();

        address.setStreet(this.street);
        address.setCity(this.city);
        address.setCountry(this.country);
        address.setZipCode(this.zipCode);

        return address;
    }
    @NotBlank(message = "Street address is required")
    @Size(min = 5, max = 100, message = "Street address must be between 5 and 100 characters")
    private String street;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City must be between 2 and 50 characters")
    private String city;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 50, message = "Country must be between 2 and 50 characters")
    private String country;

    @NotBlank(message = "Zip code is required")
    @Size(min = 3, max = 20, message = "Zip code must be between 3 and 20 characters")
    private String zipCode;
}

