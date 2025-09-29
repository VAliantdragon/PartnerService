package com.hdfclife.capstone.partner_service.partner_service.partner.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class CreatePartnerRequestDTO {

    @NotBlank(message = "Partner name cannot be empty.")
    @Size(min = 2, max = 100, message = "Partner name must be between 2 and 100 characters.")
    private String partnerName;

    @NotNull(message = "Partner type is required.")
    private String type; // We accept a String and validate it in the service

    @NotBlank(message = "Email is required.")
    @Email(message = "A valid email format is required.")
    @Size(max = 100)
    private String email;

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public LocalDate getDateOfAgreement() {
        return dateOfAgreement;
    }

    public void setDateOfAgreement(LocalDate dateOfAgreement) {
        this.dateOfAgreement = dateOfAgreement;
    }

    @NotBlank(message = "Mobile number is required.")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits.")
    private String mobile;

    @NotBlank(message = "PAN is required.")
    @Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN format.")
    private String pan;

    @NotNull(message = "Date of agreement is required.")
    @PastOrPresent(message = "Date of agreement cannot be in the future.")
    private LocalDate dateOfAgreement;

    @NotBlank(message = "Contact number is required.")
    @Size(max = 15) // Match the database column length
    private String contactNumber;

    @Pattern(regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$", message = "Invalid GST format.")
    private String gst;

    @Size(max = 255)
    private String contactAddress;

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    // Add Getters and Setters for the new fields
    public String getGst() { return gst; }
    public void setGst(String gst) { this.gst = gst; }
    public String getContactAddress() { return contactAddress; }
    public void setContactAddress(String contactAddress) { this.contactAddress = contactAddress; }



    // Include other required fields like contactNumber, etc.

}