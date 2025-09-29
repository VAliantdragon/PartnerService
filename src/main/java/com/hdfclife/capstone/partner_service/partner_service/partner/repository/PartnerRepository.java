package com.hdfclife.capstone.partner_service.partner_service.partner.repository;

import com.hdfclife.capstone.partner_service.partner_service.partner.model.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Spring Data JPA repository for the Partner entity.
 * It provides standard CRUD operations and support for advanced specifications.
 */
@Repository
public interface PartnerRepository extends JpaRepository<Partner, UUID>,JpaSpecificationExecutor<Partner> {

    /**
     * Custom query to find a partner by their email address.
     * Spring Data JPA will automatically implement this method based on its name.
     * @param email The email to search for.
     * @return An Optional containing the Partner if found.
     */
    Optional<Partner> findByEmail(String email);

    /**
     * Custom query to find a partner by their PAN.
     * @param pan The PAN to search for.
     * @return An Optional containing the Partner if found.
     */
    Optional<Partner> findByPan(String pan);
}