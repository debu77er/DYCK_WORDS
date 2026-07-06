// Function to check if a binary string is a Dyck word
function isDyckWord(s) {
  let balance = 0;
  for (let ch of s) {
    if (ch === '1') { // '('
      balance += 1;
    } else { // ch === '0', ')'
      balance -= 1;
      if (balance < 0) {
        return false;
      }
    }
  }
  return balance === 0;
}

// Function to process the binary string as per the rules
function processBinary(binStr) {
  let bits = binStr.split('');
  const zeroPositions = [];

  // Find all zero positions
  for (let i = 0; i < bits.length; i++) {
    if (bits[i] === '0') {
      zeroPositions.push(i);
    }
  }

  // Iterate through bits to process zeros
  for (let i = 0; i < bits.length; i++) {
    if (bits[i] === '0') {
      const prefix = bits.slice(0, i).join('');
      if (isDyckWord(prefix)) {
        // Insert '1' after this '0'
        bits.splice(i + 1, 0, '1');
        // Update zero positions due to insertion
        for (let j = 0; j < zeroPositions.length; j++) {
          if (zeroPositions[j] > i) {
            zeroPositions[j] += 1;
          }
        }
      } else {
        // Check if this is the last zero
        if (i === zeroPositions[zeroPositions.length - 1]) {
          bits.splice(i + 1, 0, '1');
          for (let j = 0; j < zeroPositions.length; j++) {
            if (zeroPositions[j] > i) {
              zeroPositions[j] += 1;
            }
          }
        }
      }
    }
  }
  return bits.join('');
}

// Function to balance the number of '1's and '0's by appending zeros
function balanceOnesZeros(s) {
  const countOnes = (s.match(/1/g) || []).length;
  const countZeroes = (s.match(/0/g) || []).length;
  const zerosToAppend = Math.abs(countOnes - countZeroes);
  const zerosToAdd = '0'.repeat(zerosToAppend);
  // Append zeros to make counts equal
  return s + zerosToAdd;
}

// Main processing loop
for (let num = 1; num <= 100; num++) {
  const binStr = num.toString(2); // Convert number to binary string
  const processedStr = processBinary(binStr);
  const balancedStr = balanceOnesZeros(processedStr);
  console.log(`${num}: ${balancedStr}`);
}
