/*
Question 2: Digit Reduction & Most Frequent Digit

Given an array readings of non-negative integers:
Repeatedly replace each number with the sum of its digits
Continue until each value is a single digit
Find the most frequent digit
If there is a tie, return the largest digit

Answer
Return a single digit (0–9).

🧠 Approach

For each number:
While number ≥ 10, compute digit sum
Maintain a frequency array of size 10
Find the digit with:
Highest frequency
Highest value in case of tie
 */

public class Code02 {
}

int solution(int[] readings) {
    int[] freq = new int[10];

    for (int num : readings) {
        while (num >= 10) {
            int sum = 0;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            num = sum;
        }
        freq[num]++;
    }

    int maxFreq = 0, result = 0;
    for (int i = 0; i < 10; i++) {
        if (freq[i] > maxFreq || (freq[i] == maxFreq && i > result)) {
            maxFreq = freq[i];
            result = i;
        }
    }
    return result;
}

/*

Approach

Reduce numbers to digital root
Count frequencies
Select highest frequency (tie → max digit)

Time: O(n)
Space: O(1)
 */