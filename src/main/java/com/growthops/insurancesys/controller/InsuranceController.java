/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.growthops.insurancesys.controller;

import com.growthops.insurancesys.dto.InsuranceRequest;
import com.growthops.insurancesys.models.Policy;
import com.growthops.insurancesys.service.InsuranceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;


/**
 *
 * @author jojok
 */
@Controller
@RequestMapping("/")
@SessionAttributes("insuranceRequest")
public class InsuranceController {

    private final InsuranceService insuranceService;

    public InsuranceController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @ModelAttribute("insuranceRequest")
    public InsuranceRequest insuranceRequest() {
        return new InsuranceRequest();
    }

    @GetMapping
    public String page1() {
        return "page1";
    }

    @PostMapping("/page2")
    public String page2(@ModelAttribute InsuranceRequest req) {
        return "page2";
    }

    @PostMapping("/page3")
    public String page3(@ModelAttribute InsuranceRequest req) {
        return "page3";
    }

    @PostMapping("/summary")
    public String summary(@ModelAttribute InsuranceRequest req, Model model) {
        Policy preview = insuranceService.previewPolicy(req);
        model.addAttribute("policy", preview);
        return "summary";
    }
}



