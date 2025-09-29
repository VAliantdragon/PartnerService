package com.hdfclife.capstone.partner_service.partner_service.partner.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// This DTO only contains the subset of fields that are editable.
// partnerName, pan, type, etc., are intentionally left out.
public class UpdatePartnerRequestDTO {

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    @Email(message = "A valid email format is required.")
    @Size(max = 100)
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits.")
    private String mobile;

    @Size(max = 15)
    private String contactNumber;

    @Size(max = 255)
    private String contactAddress;

    // Getters and Setters...
}