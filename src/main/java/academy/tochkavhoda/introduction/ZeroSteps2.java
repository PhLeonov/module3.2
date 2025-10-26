package academy.tochkavhoda.introduction;

import java.util.Random;

public class ZeroSteps2 {

    public int sumSquares(int count) {
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            sum += i * i;
        }
        return sum;
    }

    public int sumOdds(int count) {
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        return sum;
    }

    public double sumInverses(int count) {
        double sum = 0.0;
        for (int i = 1; i <= count; i++) {
            sum += 1.0 / i;
        }
        return sum;
    }

    public long factorial(int count) {
        long result = 1L;
        for (int i = 1; i <= count; i++) {
            result *= i;
        }
        return result;
    }

    public int prodDigits(int value) {
        int product = 1;
        int num = Math.abs(value);

        while (num > 0) {
            product *= num % 10;
            num /= 10;
        }
        return product;
    }

    public int fibonacci(int number) {
        if (number == 0)
            return 0;
        if (number == 1)
            return 1;

        int prev1 = 0;
        int prev2 = 1;
        int current = 0;

        for (int i = 2; i <= number; i++) {
            current = prev1 + prev2;
            prev1 = prev2;
            prev2 = current;
        }
        return current;
    }

    public long sum2Powers(int max) {
        long sum = 0;
        long power = 1;

        for (int i = 0; i <= max; i++) {
            sum += power;
            power *= 2;
        }
        return sum;
    }

    public int sumSquaresWithBarrier(int count, int barrier) {
        int sum = 0;
        for (int i = 1; i <= count; i++) {
            sum += i * i;
            if (sum > barrier) {
                break;
            }
        }
        return sum;
    }

    public int sumPairProd(int count1, int count2) {
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                sum += i * j;
            }
        }
        return sum;
    }

    public int sumPairProdWithBarrier(int count1, int count2, int barrier) {
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                int product = i * j;
                if (product < barrier) {
                    sum += product;
                }
            }
        }
        return sum;
    }

    public double sumInversePairProd(int count1, int count2) {
        double sum = 0.0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                sum += 1.0 / (i * j);
            }
        }
        return sum;
    }

    public int sumTripleProd(int count1, int count2, int count3) {
        int sum = 0;
        for (int i = 1; i <= count1; i++) {
            for (int j = 1; j <= count2; j++) {
                for (int k = 1; k <= count3; k++) {
                    sum += i * j * k;
                }
            }
        }
        return sum;
    }

    public double calculateE() {
        double e = 1.0;
        double term = 1.0;
        int n = 1;

        while (term >= 1E-6) {
            term /= n;
            e += term;
            n++;
        }
        return e;
    }

    public double calculatePi() {
        double pi = 0.0;
        double term;
        int sign = 1;
        int denominator = 1;

        do {
            term = 1.0 / denominator;
            pi += sign * term;
            sign *= -1;
            denominator += 2;
        } while (term >= 1E-8);

        return 4 * pi;
    }

    public double calculateCircleSquare(double length, int count) {
        Random random = new Random();
        int k = 0;
        double radius = length / 2.0;
        double centerX = length / 2.0;
        double centerY = length / 2.0;

        for (int i = 0; i < count; i++) {
            double x = random.nextDouble() * length;
            double y = random.nextDouble() * length;

            double distanceSquared = Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2);
            if (distanceSquared <= radius * radius) {
                k++;
            }
        }

        return length * length * k / count;
    }
}