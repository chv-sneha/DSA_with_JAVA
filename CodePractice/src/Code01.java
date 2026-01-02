/*
Question 1: Compare Numbers with Pivot

You are given an integer array numbers and an integer pivot.
Count how many elements are strictly greater than pivot
Count how many elements are strictly smaller than pivot

Return:
"greater" → if greater count > smaller count
"smaller" → if smaller count > greater count
"tie" → if both are equal

 */


String solution(int[] numbers, int pivot) {
    int greater = 0, less = 0;

    for (int num : numbers) {
        if (num > pivot) greater++;
        else if (num < pivot) less++;
    }

    if (greater > less) return "greater";
    if (less > greater) return "smaller";
    return "tie";
}

/*
Approach

Traverse array once
Count greater & smaller elements
Compare counts

Time: O(n)
Space: O(1)

 */