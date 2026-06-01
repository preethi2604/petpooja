package com.petpuja.util;

import java.util.Random;

public class OTPGenerator {

    // Generate 6 Digit OTP
    public static int generateOTP() {

        Random random = new Random();

        return 100000 + random.nextInt(900000);
    }

    // Generate String OTP
    public static String generateStringOTP() {

        String numbers = "0123456789";

        Random random = new Random();

        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < 6; i++) {

            otp.append(
                    numbers.charAt(
                            random.nextInt(numbers.length())
                    )
            );
        }

        return otp.toString();
    }
}