package com.growthops.insurancesys.util;


import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jojok
 */
public class NricUtil {

    /**
     *
     * @param nric
     */
    public static void validate(String nric) {
        if (!nric.matches("\\d{12}")) {
            throw new IllegalArgumentException("NRIC must be 12 digits");
        }
    }

    /**
     *
     * @param nric
     * @return
     */
    public static LocalDate extractDob(String nric) {
        String yy = nric.substring(0, 2);
        String mm = nric.substring(2, 4);
        String dd = nric.substring(4, 6);

        int year = Integer.parseInt(yy);
        year += (year > 30) ? 1900 : 2000;

        return LocalDate.of(year, Integer.parseInt(mm), Integer.parseInt(dd));
    }

    /**
     *
     * @param nric
     * @return
     */
    public static String extractGender(String nric) {
        int lastDigit = Character.getNumericValue(nric.charAt(11));
        return (lastDigit % 2 == 0) ? "F" : "M";
    }
}

