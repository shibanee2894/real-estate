package com.realestate.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PropertyListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Double price;

    @Embedded
    private Address address;

    @Temporal(TemporalType.TIMESTAMP)
    private Date listingDate;

    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Additional fields as needed

    @Embeddable
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    static
    class Address {
        private String street;
        private String city;
        private String state;
        private String country;
        private String zipCode;
    }
}

