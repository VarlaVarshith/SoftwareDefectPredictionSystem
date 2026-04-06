// public class PinFinder {

    public int findPin(int input1, int input2, int input3, int input4) {
        int minInput1 = getMinDigit(input1);
        int maxInput2 = getMaxDigit(input2);
        int minInput3 = getMinDigit(input3);
        int pin = (minInput1 *  maxInput2 *  minInput3) - input4;
        return pin;
    }
    private static int getMaxDigit(int number) {
        int maxDigit = Integer.MIN_VALUE;
        while (number > 0) {
            int digit = number % 10;
            if (digit > maxDigit) {
                maxDigit = digit;
            }
            number /= 10;
        }=
        return maxDigit;
    }
    private static int getMinDigit(int number) {
        int minDigit = Integer.MAX_VALUE;
        while (number > 0) {
            int digit = number % 10;
            if (digit < minDigit) {
                minDigit = digit;
            }
            number /= 10;
        }
        return minDigit;
    }



import java.util.*;
public static int findSumOfPrimes(int[] input1, int input2) {
    List<Integer> primes = new ArrayList<>();
    for (int num : input1) {
        if (isPrime(num)) {
            primes.add(num);
        }
    }
    if (primes.isEmpty()) {
        int sum = 0;
        for (int num : input1) {
            sum += num;
        }
        return sum;
    }
    int smallestPrime = Collections.min(primes);
    int sum = 0;
    for (int prime : primes) {
        if (prime != smallestPrime) {
            sum += prime;
        }
    }
    return sum;
}
private static boolean isPrime(int num) {
    if (num <= 1) {
        return false;
    }
    for (int i = 2; i <= Math.sqrt(num); i++) {
        if (num % i == 0) {
            return false;
        }
    }
    return true;
}

public static int findPIN(int input1, int input2, int input3, int input4) {
    int minDigit1 = getMinDigit(input1);
    int minDigit2 = getMinDigit(input2);
    int minDigit3 = getMinDigit(input3);
    
    int pin = (minDigit1 * minDigit2 * minDigit3) + input4;
    return pin;
}

private static int getMinDigit(int number) {
    int minDigit = Integer.MAX_VALUE;
    while (number > 0) {
        int digit = number % 10;
        if (digit < minDigit) {
            minDigit = digit;
        }
        number /= 10;
    }
    return minDigit;
}


import java.util.HashSet;
import java.util.Set;

public static int findFirstRepeatedNumber(int[] arr) {
    Set<Integer> seenNumbers = new HashSet<>();
    int firstElement = 0;
    boolean hasValidElement = false;
            for (int num : arr) {
        if (num > 0) {
            firstElement = num;
            hasValidElement = true;
            break;
        }
    }
            for (int num : arr) {
        if (num > 0) {
            if (seenNumbers.contains(num)) {
                return num;
            }
            seenNumbers.add(num);
        }
    }
    return hasValidElement ? firstElement : 0;
}