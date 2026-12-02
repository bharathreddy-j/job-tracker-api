package com.bharath.jobtracker.company;

import java.time.Instant;

import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 @Entity 
 @Table(name = "companies")
 public class Company {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String website;
    private String location;
   @Generated(event = EventType.INSERT)
    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;



 public String getName() {
      return name;
   }


    public void setName(String name) {
       this.name = name;
    }


    public Instant getCreatedAt() {
       return createdAt;
    }


 


 public Company() {
    
 }


 public Long getId() {
    return id;
 }

 

 public String getWebsite() {
    return website;
    
 }

 public void setWebsite(String website) {
    this.website = website;
 }

 public String getLocation() {
    return location;
 }

 public void setLocation(String location) {
    this.location = location;
 }
 }
