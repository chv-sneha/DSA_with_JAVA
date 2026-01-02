public class Code04 {
}


/*
Question 4: Pair Sum Queries with Updates

Given:
Array primary
Array secondary
List of operations

Operations:
[0, index, value] → update secondary[index]
[1, targetSum] → count pairs (i, j) where
primary[i] + secondary[j] == targetSum
Return results for only type-1 queries.

Answer
Return an array of counts for all [1, targetSum] operations.

Approach
Maintain a frequency map of secondary

For update:
Decrease old value count
Increase new value count

For count:
For each element x in primary
Look for (targetSum - x) in frequency map

Store results in order
 */

int[] solution(int[] primary, int[] secondary, int[][] operations) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int v : secondary)
        freq.put(v, freq.getOrDefault(v, 0) + 1);

    List<Integer> result = new ArrayList<>();

    for (int[] op : operations) {
        if (op[0] == 0) {
            int idx = op[1], newVal = op[2];
            int oldVal = secondary[idx];

            freq.put(oldVal, freq.get(oldVal) - 1);
            if (freq.get(oldVal) == 0) freq.remove(oldVal);

            secondary[idx] = newVal;
            freq.put(newVal, freq.getOrDefault(newVal, 0) + 1);
        }
        else {
            int target = op[1], count = 0;
            for (int x : primary)
                count += freq.getOrDefault(target - x, 0);
            result.add(count);
        }
    }

    int[] ans = new int[result.size()];
    for (int i = 0; i < result.size(); i++)
        ans[i] = result.get(i);

    return ans;
}

/*
Approach

Maintain frequency map of secondary
Updates in O(1)
Queries in O(n)
Time: O(Q × n)
Space: O(n)

 */