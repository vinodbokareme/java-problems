package com.translate_Idea_2_code;

/**
 * Author: Vinod Bokare
 * Created on: 11/8/2025

 * This class demonstrates Integer caching behavior in Java:
 * - By default, Java caches Integer values from -128 to 127
 * - When using JVM option -Djava.lang.Integer.IntegerCache.high=2000, the cache extends up to 2000

 * Output WITHOUT the JVM option:
 * - "a and b are NOT equal using == operator" (because 2000 is outside default cache)
 * - "a and b are equal using equals() method" (because equals() compares values)

 * Output WITH the JVM option -Djava.lang.Integer.IntegerCache.high=2000:
 * - "a and b are equal using == operator" (because 2000 is now within cache)
 * - "a and b are equal using equals() method" (because equals() compares values)

 * The == operator compares object references, while equals() compares actual values.
 */
public class IntegersEquality {
    public static void main(String[] args) {

        Integer a = 2000;
        Integer b = 2000;

        if (a == b) {
            System.out.println("a and b are equal using == operator");
        } else {
            System.out.println("a and b are NOT equal using == operator");
        }

        if (a.equals(b)) {
            System.out.println("a and b are equal using equals() method");
        } else {
            System.out.println("a and b are NOT equal using equals() method");
        }

    }
}
