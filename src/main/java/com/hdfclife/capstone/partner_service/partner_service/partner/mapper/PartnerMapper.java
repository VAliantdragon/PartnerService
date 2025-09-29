package com.hdfclife.capstone.partner_service.partner_service.partner.mapper;

import com.hdfclife.capstone.partner_service.partner_service.partner.dto.CreatePartnerRequestDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.PartnerResponseDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.model.Partner;
import com.hdfclife.capstone.partner_service.partner_service.partner.model.PartnerType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * A component responsible for mapping between Partner entities and DTOs.
 * This centralizes the conversion logic, keeping services and controllers clean.
 */
@Component
public class PartnerMapper {

    /**
     * Converts a CreatePartnerRequestDTO to a Partner entity.
     * @param requestDTO The DTO containing the data for the new partner.
     * @return A new Partner entity ready to be saved to the database.
     */
    public Partner toEntity(CreatePartnerRequestDTO requestDTO) {
        Partner partner = new Partner();
        partner.setPartnerName(requestDTO.getPartnerName());
        // Convert the String type from the DTO to the PartnerType enum
        partner.setType(PartnerType.valueOf(requestDTO.getType()));
        partner.setEmail(requestDTO.getEmail());
        partner.setMobile(requestDTO.getMobile());
        partner.setPan(requestDTO.getPan());
        partner.setDateOfAgreement(requestDTO.getDateOfAgreement());

        // THIS IS THE FIX: Set the contact number from the DTO
        partner.setContactNumber(requestDTO.getContactNumber());

        // You should also set any other fields from the DTO here,
        // like gst and contactAddress, even if they are optional.
        partner.setGst(requestDTO.getGst());
        partner.setContactAddress(requestDTO.getContactAddress());
        partner.setGst(requestDTO.getGst());
        partner.setContactAddress(requestDTO.getContactAddress());
        return partner;
    }

    /**
     * Converts a Partner entity to a PartnerResponseDTO.
     * This is used to safely expose partner data via the API.
     * @param partner The entity fetched from the database.
     * @return A DTO containing the partner's public information.
     */
    public PartnerResponseDTO toResponseDTO(Partner partner) {
        PartnerResponseDTO dto = new PartnerResponseDTO();
        dto.setId(partner.getId());
        dto.setPartnerName(partner.getPartnerName());
        dto.setType(partner.getType().name());
        dto.setEmail(partner.getEmail());
        dto.setMobile(partner.getMobile());
        dto.setPan(partner.getPan());
        dto.setCreatedAt(partner.getCreatedAt());
        // Set other fields for the response...

        dto.setContactNumber(partner.getContactNumber());
        dto.setGst(partner.getGst());
        dto.setContactAddress(partner.getContactAddress());
        dto.setDateOfAgreement(partner.getDateOfAgreement());
        return dto;
    }

    /**
     * Converts a list of Partner entities to a list of PartnerResponseDTOs.
     * @param partners The list of entities from the database.
     * @return A list of DTOs.
     */
    public List<PartnerResponseDTO> toResponseDTOs(List<Partner> partners) {
        return partners.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}