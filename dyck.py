def is_dyck_word(s):
    """
    Check if the binary string s (with '1' as '(' and '0' as ')') is a Dyck word.
    """
    balance = 0
    for ch in s:
        if ch == '1':  # '('
            balance += 1
        else:  # ch == '0', ')'
            balance -= 1
            if balance < 0:
                return False
    return balance == 0

def process_binary(bin_str):
    """
    Process the binary string as per the rules.
    """
    bits = list(bin_str)
    last_zero_index = None
    zero_positions = []

    # Find all zero positions
    for i, bit in enumerate(bits):
        if bit == '0':
            zero_positions.append(i)

    for i, bit in enumerate(bits):
        if bit == '0':
            # Check if prefix up to this position is a Dyck word
            prefix = bits[:i]
            if is_dyck_word(prefix):
                # Insert '1' after this '0'
                bits.insert(i+1, '1')
                # Update zero_positions because list changed
                zero_positions = [pos if pos <= i else pos+1 for pos in zero_positions]
            else:
                # Check if this is the last zero
                if i == zero_positions[-1]:
                    bits.insert(i+1, '1')
                    zero_positions = [pos if pos <= i else pos+1 for pos in zero_positions]
    return ''.join(bits)

def balance_ones_zeroes(s):
    """
    Append zeros to make the number of '1's and '0's equal.
    """
    count_ones = s.count('1')
    count_zeroes = s.count('0')
    zeros_to_append = abs(count_ones - count_zeroes)
    if count_ones > count_zeroes:
        s += '0' * zeros_to_append
    else:
        s += '0' * zeros_to_append
    return s

# Main processing
for num in range(1, 101):
    bin_str = bin(num)[2:]  # Convert to binary without '0b'
    processed_str = process_binary(bin_str)
    balanced_str = balance_ones_zeroes(processed_str)
    print(f"{num}: {balanced_str}")
