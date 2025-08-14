package com.example.algorithm;

import java.math.BigInteger;

public class PeriodFactoring {

	public static void main(String[] args) {
        // The number we want to factor. Must be a composite number.
        BigInteger N = new BigInteger("35"); // Example: 35 = 5 * 7
        
        // A random base 'a' such that 1 < a < N.
        BigInteger a = new BigInteger("12"); // Let's try base 12
        
        System.out.println("Trying to factor N = " + N + " using a = " + a);
        System.out.println("----------------------------------------------");

        // The modular exponentiation function: f(x) = a^x mod N
        // We're looking for the period 'r' where a^r mod N = 1.
        BigInteger one = BigInteger.ONE;
        BigInteger x = BigInteger.ONE;
        BigInteger result;

        // Loop to find the period 'r'
        while (true) {
            // Calculate a^x mod N
            result = a.modPow(x, N);
            
            // Check if the result is 1
            if (result.equals(one)) {
                System.out.println("Found a period 'r' = " + x);
                
                // Now, try to use this period to find factors
                BigInteger r = x;
                
                // Condition 1: Period 'r' must be even.
                if (r.mod(new BigInteger("2")).equals(BigInteger.ZERO)) {
                    System.out.println("The period 'r' is even, which is a good sign.");
                    
                    // Condition 2: Calculate a^(r/2) mod N
                    BigInteger r_half = r.divide(new BigInteger("2"));
                    BigInteger a_r_half_mod_N = a.modPow(r_half, N);
                    
                    // Condition 3: a^(r/2) mod N must not be equal to -1 (or N-1).
                    if (!a_r_half_mod_N.equals(N.subtract(one))) {
                        System.out.println("a^(r/2) mod N is not -1, proceeding to find factors.");

                        // Calculate the two potential factors using GCD
                        BigInteger factor1 = a_r_half_mod_N.subtract(one).gcd(N);
                        BigInteger factor2 = a_r_half_mod_N.add(one).gcd(N);
                        
                        System.out.println("Factor 1: gcd(a^(r/2)-1, N) = " + factor1);
                        System.out.println("Factor 2: gcd(a^(r/2)+1, N) = " + factor2);
                        
                        // Check if the factors are trivial (1 or N)
                        if (!factor1.equals(one) && !factor1.equals(N)) {
                             System.out.println("\nSUCCESS! Found a non-trivial factor: " + factor1);
                        }
                        if (!factor2.equals(one) && !factor2.equals(N)) {
                            System.out.println("SUCCESS! Found a non-trivial factor: " + factor2);
                        }
                        
                    } else {
                        System.out.println("a^(r/2) mod N is -1, this base doesn't work. Try a different 'a'.");
                    }
                    
                } else {
                    System.out.println("The period 'r' is odd, which won't help us here. Try a different 'a'.");
                }
                
                break; // Exit the loop after finding the period and trying to factor
            }
            
            // Increment the exponent for the next iteration
            x = x.add(BigInteger.ONE);
        }
    }

}
