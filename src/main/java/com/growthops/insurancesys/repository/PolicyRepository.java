package com.growthops.insurancesys.repository;


import com.growthops.insurancesys.models.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jojok
 */
public interface PolicyRepository extends JpaRepository<Policy, Long> {
}

