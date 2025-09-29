package com.hdfclife.capstone.partner_service.partner_service.partner.service;

import com.hdfclife.capstone.partner_service.partner_service.partner.model.Partner;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * A utility class for creating dynamic JPA Specifications for the Partner entity.
 * This is used for building complex, conditional WHERE clauses for filtering.
 */
@Component
public class PartnerSpecification {

    public Specification<Partner> getPartnersByCriteria(String query, String type) {
        // Start with a specification that does nothing (selects all)
        Specification<Partner> spec = Specification.where(null);

        // If a query parameter is provided, add a LIKE condition for name or email
        if (StringUtils.hasText(query)) {
            spec = spec.and(hasTextInNameOrEmail(query));
        }

        // If a type parameter is provided, add an EQUALS condition for the type
        if (StringUtils.hasText(type)) {
            spec = spec.and(hasType(type));
        }

        return spec;
    }

    private Specification<Partner> hasTextInNameOrEmail(String query) {
        return (root, criteriaQuery, criteriaBuilder) ->
                criteriaBuilder.or(
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("partnerName")), "%" + query.toLowerCase() + "%"),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), "%" + query.toLowerCase() + "%")
                );
    }

    private Specification<Partner> hasType(String type) {
        return (root, criteriaQuery, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("type").as(String.class), type);
    }
}