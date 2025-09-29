package com.hdfclife.capstone.partner_service.partner_service.partner.service;

import com.hdfclife.capstone.partner_service.partner_service.common.exception.ResourceNotFoundException;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.CreatePartnerRequestDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.PartnerResponseDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.UpdatePartnerRequestDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.mapper.PartnerMapper;
import com.hdfclife.capstone.partner_service.partner_service.partner.model.Partner;
import com.hdfclife.capstone.partner_service.partner_service.partner.repository.PartnerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class PartnerService {

    private final PartnerRepository partnerRepository;
    private final PartnerMapper partnerMapper;
    private final PartnerSpecification partnerSpecification;

    // Use constructor injection for all dependencies
    public PartnerService(PartnerRepository partnerRepository, PartnerMapper partnerMapper, PartnerSpecification partnerSpecification) {
        this.partnerRepository = partnerRepository;
        this.partnerMapper = partnerMapper;
        this.partnerSpecification = partnerSpecification;
    }

    @Transactional(readOnly = true)
    public Page<PartnerResponseDTO> listPartners(String query, String type, Pageable pageable) {
        Specification<Partner> spec = partnerSpecification.getPartnersByCriteria(query, type);
        Page<Partner> partnerPage = partnerRepository.findAll(spec, pageable);
        return partnerPage.map(partnerMapper::toResponseDTO);
    }

    @Transactional(readOnly = true)
    public PartnerResponseDTO getPartnerById(UUID id) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", id));
        return partnerMapper.toResponseDTO(partner);
    }

    @Transactional
    public PartnerResponseDTO createPartner(CreatePartnerRequestDTO requestDTO) {
        // Here you would add checks for duplicate email/pan
        String email = requestDTO.getEmail().toLowerCase();
        if (partnerRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new IllegalArgumentException("A partner with this email already exists.");
        }
        if (partnerRepository.findByPan(requestDTO.getPan()).isPresent()) {
            throw new IllegalArgumentException("A partner with this PAN number already exists.");
        }
        Partner partner = partnerMapper.toEntity(requestDTO);
        Partner savedPartner = partnerRepository.save(partner);
        return partnerMapper.toResponseDTO(savedPartner);
    }

    @Transactional
    public PartnerResponseDTO updatePartner(UUID id, UpdatePartnerRequestDTO requestDTO) {
        Partner partnerToUpdate = partnerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Partner", "id", id));

        if (requestDTO.getEmail() != null) {
            // Check if the new email is already taken by ANOTHER partner
            Optional<Partner> existingPartner = partnerRepository.findByEmail(requestDTO.getEmail());
            if (existingPartner.isPresent() && !existingPartner.get().getId().equals(id)) {
                throw new IllegalArgumentException("This email address is already in use by another partner.");
            }
            partnerToUpdate.setEmail(requestDTO.getEmail());
        }

        // Update mobile if provided
        if (requestDTO.getMobile() != null) {
            partnerToUpdate.setMobile(requestDTO.getMobile());
        }

        // --- THIS IS THE FIX ---
        // Add the logic for the other editable fields

        // Update contactNumber if provided
        if (requestDTO.getContactNumber() != null) {
            partnerToUpdate.setContactNumber(requestDTO.getContactNumber());
        }

        // Update contactAddress if provided
        if (requestDTO.getContactAddress() != null) {
            partnerToUpdate.setContactAddress(requestDTO.getContactAddress());
        }
        // --- END OF FIX ---
        Partner updatedPartner = partnerRepository.save(partnerToUpdate);
        return partnerMapper.toResponseDTO(updatedPartner);
    }
}