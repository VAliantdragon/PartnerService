package com.hdfclife.capstone.partner_service.partner_service.partner.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public class PartnerResponseDTO {
    private UUID id;
    private String partnerName;
    private String type;
    private String email;
    private String mobile;
    private String contactNumber;
    private String pan;

    public String getGst() {
        return gst;
    }

    public void setGst(String gst) {
        this.gst = gst;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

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

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public LocalDate getDateOfAgreement() {
        return dateOfAgreement;
    }

    public void setDateOfAgreement(LocalDate dateOfAgreement) {
        this.dateOfAgreement = dateOfAgreement;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    private String gst;
    private String contactAddress;
    private LocalDate dateOfAgreement;
    private Instant createdAt;

}