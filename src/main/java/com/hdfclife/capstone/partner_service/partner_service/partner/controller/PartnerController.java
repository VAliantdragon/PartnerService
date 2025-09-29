package com.hdfclife.capstone.partner_service.partner_service.partner.controller;

import com.hdfclife.capstone.partner_service.partner_service.common.dto.PagedResponseDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.CreatePartnerRequestDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.PartnerResponseDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.dto.UpdatePartnerRequestDTO;
import com.hdfclife.capstone.partner_service.partner_service.partner.service.PartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/partners")
@Tag(name = "Partner Management", description = "APIs for creating, reading, and updating partners.")
public class PartnerController {

    private final PartnerService partnerService;

    // Use constructor injection for the service
    public PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @Operation(summary = "Create a new partner", description = "Onboards a new partner into the system.")
    @ApiResponse(responseCode = "201", description = "Partner created successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PartnerResponseDTO.class)))
    @ApiResponse(responseCode = "400", description = "Invalid input data provided.")
    @PostMapping
    public ResponseEntity<PartnerResponseDTO> createPartner(@Valid @RequestBody CreatePartnerRequestDTO requestDTO) {
        PartnerResponseDTO newPartner = partnerService.createPartner(requestDTO);
        return new ResponseEntity<>(newPartner, HttpStatus.CREATED);
    }

    @Operation(summary = "Get a partner by their unique ID")
    @ApiResponse(responseCode = "200", description = "Partner found",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PartnerResponseDTO.class)))
    @ApiResponse(responseCode = "404", description = "Partner not found with the given ID.")
    @GetMapping("/{partnerId}")
    public ResponseEntity<PartnerResponseDTO> getPartnerById(@PathVariable UUID partnerId) {
        PartnerResponseDTO partner = partnerService.getPartnerById(partnerId);
        return ResponseEntity.ok(partner);
    }

    @Operation(summary = "Update an existing partner's details",
            description = "Updates a limited, editable subset of a partner's information.")
    @ApiResponse(responseCode = "200", description = "Partner updated successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PartnerResponseDTO.class)))
    @ApiResponse(responseCode = "404", description = "Partner not found with the given ID.")
    @PatchMapping("/{partnerId}")
    public ResponseEntity<PartnerResponseDTO> updatePartner(
            @PathVariable UUID partnerId,
            @RequestBody UpdatePartnerRequestDTO requestDTO) {
        PartnerResponseDTO updatedPartner = partnerService.updatePartner(partnerId, requestDTO);
        return ResponseEntity.ok(updatedPartner);
    }

    @Operation(summary = "List all partners with filtering, sorting, and pagination",
            description = "Provides a paginated list of partners. Supports filtering by a general query term and by partner type. Supports multi-column sorting.")
    @Parameter(in = ParameterIn.QUERY, name = "page", description = "Page number (0-indexed)", schema = @Schema(type = "integer"))
    @Parameter(in = ParameterIn.QUERY, name = "size", description = "Number of items per page", schema = @Schema(type = "integer"))
    @Parameter(in = ParameterIn.QUERY, name = "sort", description = "Sort criteria (e.g., 'partnerName,asc' or 'createdAt,desc')", schema = @Schema(type = "string"))
    @GetMapping
    public ResponseEntity<PagedResponseDTO<PartnerResponseDTO>> listPartners(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String type,
            @PageableDefault(size = 20, sort = "createdAt,desc") Pageable pageable) {
        Page<PartnerResponseDTO> partnerPage = partnerService.listPartners(query, type, pageable);
        PagedResponseDTO<PartnerResponseDTO> response = new PagedResponseDTO<>(
                partnerPage.getContent(),
                partnerPage.getNumber(),
                partnerPage.getSize(),
                partnerPage.getTotalElements(),
                partnerPage.getTotalPages(),
                partnerPage.isLast()
        );
        return ResponseEntity.ok(response);
    }
}