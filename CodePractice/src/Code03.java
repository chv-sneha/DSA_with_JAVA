/*
Question 3: Maximum Expression Value in Grid

You are given a 2D grid puzzle containing digits and operators (+, -).
A valid expression:
Starts from a digit
Moves only right OR down

Alternates: digit → operator → digit
Ends with a digit
Must contain at least one operator
Find the maximum value of any valid expression.

Answer

Return the maximum integer value obtainable.

Approach

Start from every digit cell
Explore:
Right direction
Down direction
While moving:
Enforce alternation rules
Track if at least one operator is used
Update result only after full digit → operator → digit
Ignore paths ending with operator
Keep global maximum
 */

public class Code03 {
}


int solution(char[][] puzzle) {
    int rows = puzzle.length;
    int cols = puzzle[0].length;
    int max = Integer.MIN_VALUE;

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (Character.isDigit(puzzle[r][c])) {

                int right = evaluate(puzzle, r, c, 0, 1);
                int down  = evaluate(puzzle, r, c, 1, 0);

                if (right != Integer.MIN_VALUE) {
                    max = Math.max(max, right);
                }
                if (down != Integer.MIN_VALUE) {
                    max = Math.max(max, down);
                }
            }
        }
    }
    return max;
}

int evaluate(char[][] puzzle, int r, int c, int dr, int dc) {

    int value = puzzle[r][c] - '0';
    char last = 'd';            // last char type: d = digit, o = operator
    int sign = 1;

    int best = Integer.MIN_VALUE;
    boolean hasFullExpression = false;

    r += dr;
    c += dc;

    while (r >= 0 && c >= 0 &&
            r < puzzle.length &&
            c < puzzle[0].length) {

        char ch = puzzle[r][c];

        if (Character.isDigit(ch)) {

            if (last == 'd') break;    // no consecutive digits

            value += sign * (ch - '0');
            last = 'd';

            hasFullExpression = true;  // digit after operator found
            best = Math.max(best, value);

        }
        else if (ch == '+' || ch == '-') {

            if (last != 'd') break;    // operator must follow digit

            sign = (ch == '+') ? 1 : -1;
            last = 'o';
        }
        else {
            break;
        }

        r += dr;
        c += dc;
    }

    // Must contain digit → operator → digit
    if (!hasFullExpression) {
        return Integer.MIN_VALUE;
    }

    // Must end on digit
    if (last == 'o') {
        return Integer.MIN_VALUE;
    }

    return best;
}

/*
Edge Cases (Quick Revision)

Single digit only ("9") → ❌ Invalid (needs operator)
Digit + operator ("9 +") → ❌ Invalid (must end with digit)
Consecutive digits ("2 3") → ❌ Blocked
Consecutive operators ("+ -") → ❌ Blocked
Ends with operator ("4 + 2 -") → ❌ Whole path rejected
Prefix expressions ("9 + 2 - 5 + 7") → ✅ Allowed
Direction → Only RIGHT or DOWN
Negative values → ✅ Supported

Complexity

Time: O(R × C × max(R, C))
Space: O(1)

 */
