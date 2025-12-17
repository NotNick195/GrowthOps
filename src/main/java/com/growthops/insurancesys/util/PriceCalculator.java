package com.growthops.insurancesys.util;


import com.growthops.insurancesys.models.enums.CoverageType;
import com.growthops.insurancesys.models.enums.PlanType;
import com.growthops.insurancesys.models.enums.TravelArea;
import java.math.BigDecimal;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jojok
 */
public class PriceCalculator {

    /**
     *
     * @param coverage
     * @param plan
     * @param area
     * @param days
     * @return
     */
    public static BigDecimal calculate(
            CoverageType coverage,
            PlanType plan,
            TravelArea area,
            long days
    ) {

        if (coverage == CoverageType.ANNUAL && area == TravelArea.AREA_4) {
            throw new IllegalArgumentException("Area 4 not allowed for annual coverage");
        }

        if (coverage == CoverageType.ANNUAL) {
            return annualPrice(plan, area);
        }

        return dailyPrice(plan, area).multiply(BigDecimal.valueOf(days));
    }

    private static BigDecimal dailyPrice(PlanType plan, TravelArea area) {
        return switch (plan) {
            case PLAN_A -> switch (area) {
                case AREA_1 -> BigDecimal.valueOf(10);
                case AREA_2 -> BigDecimal.valueOf(15);
                case AREA_3 -> BigDecimal.valueOf(20);
                case AREA_4 -> BigDecimal.valueOf(5);
            };
            case PLAN_B -> switch (area) {
                case AREA_1 -> BigDecimal.valueOf(20);
                case AREA_2 -> BigDecimal.valueOf(30);
                case AREA_3 -> BigDecimal.valueOf(40);
                case AREA_4 -> BigDecimal.valueOf(10);
            };
        };
    }

    private static BigDecimal annualPrice(PlanType plan, TravelArea area) {
        return switch (plan) {
            case PLAN_A -> switch (area) {
                case AREA_1 -> BigDecimal.valueOf(100);
                case AREA_2 -> BigDecimal.valueOf(150);
                case AREA_3 -> BigDecimal.valueOf(200);
                default -> throw new IllegalArgumentException();
            };
            case PLAN_B -> switch (area) {
                case AREA_1 -> BigDecimal.valueOf(150);
                case AREA_2 -> BigDecimal.valueOf(200);
                case AREA_3 -> BigDecimal.valueOf(250);
                default -> throw new IllegalArgumentException();
            };
        };
    }
}

