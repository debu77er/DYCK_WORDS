import java.util.ArrayList;
import java.util.List;

public class DyckWordProcessor {

    // Function to check if a binary string (with '1' as '(' and '0' as ')') is a Dyck word
    public static boolean isDyckWord(String s) {
        int balance = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '1') { // '('
                ++balance;
            } else { // ')'
                --balance;
                if (balance < 0) {
                    return false;
                }
            }
        }
        return balance == 0;
    }

    // Function to process the binary string as per the rules
    public static String processBinary(String binStr) {
        List<Character> bits = new ArrayList<>();
        for (char ch : binStr.toCharArray()) {
            bits.add(ch);
        }

        List<Integer> zeroPositions = new ArrayList<>();
        // Find all zero positions
        for (int i = 0; i < bits.size(); i++) {
            if (bits.get(i) == '0') {
                zeroPositions.add(i);
            }
        }

        int totalZeroPositions = zeroPositions.size();

        for (int i = 0; i < bits.size(); i++) {
            if (bits.get(i) == '0') {
                // Check if prefix up to this position is a Dyck word
                StringBuilder prefixBuilder = new StringBuilder();
                for (int j = 0; j < i; j++) {
                    prefixBuilder.append(bits.get(j));
                }
                String prefix = prefixBuilder.toString();

                if (isDyckWord(prefix)) {
                    // Insert '1' after this '0'
                    bits.add(i + 1, '1');
                    // Update zero positions
                    for (int j = 0; j < zeroPositions.size(); j++) {
                        if (zeroPositions.get(j) > i) {
                            zeroPositions.set(j, zeroPositions.get(j) + 1);
                        }
                    }
                } else {
                    // Check if this is the last zero
                    if (i == zeroPositions.get(zeroPositions.size() - 1)) {
                        bits.add(i + 1, '1');
                        for (int j = 0; j < zeroPositions.size(); j++) {
                            if (zeroPositions.get(j) > i) {
                                zeroPositions.set(j, zeroPositions.get(j) + 1);
                            }
                        }
                    }
                }
            }
        }

        // Convert list back to string
        StringBuilder result = new StringBuilder();
        for (char ch : bits) {
            result.append(ch);
        }
        return result.toString();
    }

    // Function to balance the number of '1's and '0's by appending zeros
    public static String balanceOneZeroes(String s) {
        int countOnes = 0;
        int countZeroes = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '1') {
                countOnes++;
            } else if (ch == '0') {
                countZeroes++;
            }
        }

        int zerosToAppend = Math.abs(countOnes - countZeroes);
        StringBuilder result = new StringBuilder(s);
        for (int i = 0; i < zerosToAppend; i++) {
            result.append('0');
        }
        return result.toString();
    }

    public static void main(String[] args) {
        for (int num = 1; num <= 100; num++) {
            // Convert number to binary string
            String binStr = Integer.toBinaryString(num);

            // Process binary string
            String processedStr = processBinary(binStr);
            // Balance zeros and ones
            String balancedStr = balanceOneZeroes(processedStr);

            System.out.println(num + ": " + balancedStr);
        }
    }
}
