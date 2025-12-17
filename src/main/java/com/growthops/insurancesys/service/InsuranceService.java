package com.growthops.insurancesys.service;


import com.growthops.insurancesys.dto.InsuranceRequest;
import com.growthops.insurancesys.models.Customer;
import com.growthops.insurancesys.models.Policy;
import com.growthops.insurancesys.models.enums.CoverageType;
import com.growthops.insurancesys.repository.CustomerRepository;
import com.growthops.insurancesys.repository.PolicyRepository;
import com.growthops.insurancesys.util.NricUtil;
import com.growthops.insurancesys.util.PriceCalculator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.springframework.stereotype.Service;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jojok
 */
@Service
public class InsuranceService {

    private final CustomerRepository customerRepo;
    private final PolicyRepository policyRepo;

    /**
     *
     * @param c
     * @param p
     */
    public InsuranceService(CustomerRepository c, PolicyRepository p) {
        this.customerRepo = c;
        this.policyRepo = p;
    }
    
    /**
     * 
     * @param req
     * @return p
     */
    public Policy previewPolicy(InsuranceRequest req) {
    LocalDate endDate = req.getCoverageType() == CoverageType.ANNUAL
            ? req.getStartDate().plusYears(1).minusDays(1)
            : req.getStartDate().plusDays(180);

    long days = ChronoUnit.DAYS.between(req.getStartDate(), endDate) + 1;

    BigDecimal price = PriceCalculator.calculate(
            req.getCoverageType(),
            req.getPlanType(),
            req.getTravelArea(),
            days
    );

    Policy p = new Policy();
    p.setCoverageType(req.getCoverageType());
    p.setTravelArea(req.getTravelArea());
    p.setPlanType(req.getPlanType());
    p.setStartDate(req.getStartDate());
    p.setEndDate(endDate);
    p.setPrice(price);
    return p;
}


    /**
     *
     * @param req
     * @return
     */
    public Policy createPolicy(InsuranceRequest req) {

        NricUtil.validate(req.getNric());

        LocalDate dob = NricUtil.extractDob(req.getNric());
        String gender = NricUtil.extractGender(req.getNric());

        LocalDate endDate = req.getCoverageType() == CoverageType.ANNUAL
                ? req.getStartDate().plusYears(1).minusDays(1)
                : req.getStartDate().plusDays(180);

        long days = ChronoUnit.DAYS.between(req.getStartDate(), endDate) + 1;

        BigDecimal price = PriceCalculator.calculate(
                req.getCoverageType(),
                req.getPlanType(),
                req.getTravelArea(),
                days
        );

        Customer customer = new Customer();
        customer.setFullName(req.getFullName());
        customer.setNric(req.getNric());
        customer.setDateOfBirth(dob);
        customer.setGender(gender);
        customer.setEmail(req.getEmail());
        customer.setMobile(req.getMobile());
        customer.setAddress1(req.getAddress1());
        customer.setAddress2(req.getAddress2());
        customer.setPostCode(req.getPostCode());

        customerRepo.save(customer);

        Policy policy = new Policy();
        policy.setCustomer(customer);
        policy.setCoverageType(req.getCoverageType());
        policy.setTravelArea(req.getTravelArea());
        policy.setPlanType(req.getPlanType());
        policy.setStartDate(req.getStartDate());
        policy.setEndDate(endDate);
        policy.setPrice(price);

        return policyRepo.save(policy);
    }
}

