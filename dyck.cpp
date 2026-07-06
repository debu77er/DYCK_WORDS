#include <iostream>
#include <string>
#include <vector>
#include <algorithm>
#include <cstdlib>

// Function to check if a binary string (with '1' as '(' and '0' as ')') is a Dyck word
bool isDyckWord(const std::string& s) {
    int balance = 0;
    for (char ch : s) {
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
std::string processBinary(const std::string& bin_str) {
    std::vector<char> bits(bin_str.begin(), bin_str.end());
    std::vector<int> zero_positions;

    // Find all zero positions
    for (size_t i = 0; i < bits.size(); ++i) {
        if (bits[i] == '0') {
            zero_positions.push_back(i);
        }
    }

    size_t total_zero_positions = zero_positions.size();

    for (size_t i = 0; i < bits.size(); ++i) {
        if (bits[i] == '0') {
            // Check if prefix up to this position is a Dyck word
            std::string prefix(bits.begin(), bits.begin() + i);
            if (isDyckWord(prefix)) {
                // Insert '1' after this '0'
                bits.insert(bits.begin() + i + 1, '1');
                // Update zero_positions because list changed
                for (size_t j = 0; j < zero_positions.size(); ++j) {
                    if (zero_positions[j] > i) {
                        zero_positions[j]++;
                    }
                }
            } else {
                // Check if this is the last zero
                if (i == zero_positions.back()) {
                    bits.insert(bits.begin() + i + 1, '1');
                    for (size_t j = 0; j < zero_positions.size(); ++j) {
                        if (zero_positions[j] > i) {
                            zero_positions[j]++;
                        }
                    }
                }
            }
        }
    }
    return std::string(bits.begin(), bits.end());
}

// Function to balance the number of '1's and '0's by appending zeros
std::string balanceOneZeroes(const std::string& s) {
    int count_ones = 0;
    int count_zeroes = 0;

    for (char ch : s) {
        if (ch == '1') ++count_ones;
        else if (ch == '0') ++count_zeroes;
    }

    int zeros_to_append = std::abs(count_ones - count_zeroes);
    std::string result = s;
    result += std::string(zeros_to_append, '0');

    return result;
}

int main() {
    for (int num = 1; num <= 100; ++num) {
        // Convert number to binary string
        std::string bin_str;
        int n = num;
        while (n > 0) {
            bin_str = (n % 2 == 0 ? '0' : '1') + bin_str;
            n /= 2;
        }

        // Process binary string
        std::string processed_str = processBinary(bin_str);
        // Balance zeros and ones
        std::string balanced_str = balanceOneZeroes(processed_str);

        std::cout << num << ": " << balanced_str << std::endl;
    }

    return 0;
}
