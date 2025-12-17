package com.growthops.insurancesys.models;


import com.growthops.insurancesys.models.enums.CoverageType;
import com.growthops.insurancesys.models.enums.PlanType;
import com.growthops.insurancesys.models.enums.TravelArea;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "policy")
public class Policy {

    public Policy() {}
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Enumerated(EnumType.STRING)
    private CoverageType coverageType;

    @Enumerated(EnumType.STRING)
    private TravelArea travelArea;

    @Enumerated(EnumType.STRING)
    private PlanType planType;

    private LocalDate startDate;
    private LocalDate endDate;

    private BigDecimal price;

    // ===== Getters & Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public CoverageType getCoverageType() {
        return coverageType;
    }

    public void setCoverageType(CoverageType coverageType) {
        this.coverageType = coverageType;
    }

    public TravelArea getTravelArea() {
        return travelArea;
    }

    public void setTravelArea(TravelArea travelArea) {
        this.travelArea = travelArea;
    }

    public PlanType getPlanType() {
        return planType;
    }

    public void setPlanType(PlanType planType) {
        this.planType = planType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
