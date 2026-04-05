package com.marketplace.ecommerce_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    @NotBlank(message = "Street address is required")
    @Size(min = 5, max = 100, message = "Street address must be between 5 and 100 characters")
    @Column(name = "street", length = 100)
    private String street;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 50, message = "City must be between 2 and 50 characters")
    @Column(name = "city", length = 50)
    private String city;

    @NotBlank(message = "Country is required")
    @Size(min = 2, max = 50, message = "Country must be between 2 and 50 characters")
    @Column(name = "country", length = 50)
    private String country;

    @NotBlank(message = "Zip code is required")
    @Pattern(regexp = "^[0-9A-Z\\s-]{3,20}$", message = "Zip code must be between 3 and 20 characters and contain only alphanumeric characters, spaces, and hyphens")
    @Column(name = "zip_code", length = 20)
    private String zipCode;

    public Address toEntity(){
        Address address = new Address();

        address.setStreet(this.street);
        address.setCity(this.city);
        address.setCountry(this.country);
        address.setZipCode(this.zipCode);

        return address;
    }
}

