package com.bharath.jobtracker.company;

import java.time.Instant;

public record CompanyResponse(Long id, String name, String website, String location, Instant createdAt) {

    public static CompanyResponse from(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getWebsite(),
                company.getLocation(),
                company.getCreatedAt()
        );
    }   
}