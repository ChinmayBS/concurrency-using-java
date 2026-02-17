public class PrimeNumberChecker {
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int id = 3; id * id <= n; id++) {
            if (n % id == 0) {
                return false;
            }
        }
        return true;
    }
}
