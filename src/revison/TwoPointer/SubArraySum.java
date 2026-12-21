/*
 * Problem : Count subarrays with sum k (positive numbers only)
 * Pattern : Sliding window / two pointers; shrink while sum > k
 * Time    : O(n)   Space: O(1)
 * Edge    : single element, no match, every element equals k, overlapping matches
 * Not for : zeros or negatives -> use prefix sum + HashMap (LC 560)
 * Mistakes: fell through to the diff line after j++ (index out of bounds);
 *           missing param type; reused variable name i
 */

public int countSubArray(int nums[], int k)
{
    int i = 0, j = 1, count = 0;
    int n = nums.length;

    if (nums[0] == k) count++;

    for (int x = 1; x < n; x++)
    {
        nums[x] = nums[x - 1] + nums[x];
    }

    while (j < n)
    {
        if (nums[j] == k)
        {
            count++;
            j++;
            continue;          // <-- added: skip the diff line for the new j
        }

        int diff = nums[j] - nums[i];
        if (diff == k)
        {
            count++;
            i++;
            j++;
        }
        else if (diff < k)
        {
            j++;
        }
        else
        {
            i++;
            if (i == j) j++;
        }
    }
    return count;
}
