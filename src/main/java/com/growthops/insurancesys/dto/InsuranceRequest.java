package com.growthops.insurancesys.dto;


import com.growthops.insurancesys.models.enums.CoverageType;
import com.growthops.insurancesys.models.enums.PlanType;
import com.growthops.insurancesys.models.enums.TravelArea;
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jojok
 */
public class InsuranceRequest {

    private String fullName;
    private String nric;
    private String email;
    private String mobile;
    private String address1;
    private String address2;
    private String postCode;

    private CoverageType coverageType;
    private TravelArea travelArea;
    private PlanType planType;

    private LocalDate startDate;

    public String getFullName() {
        return fullName;
    }
     public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getNric() {
        return nric;
    }

    public void setNric(String nric) {
        this.nric = nric;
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

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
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
}


