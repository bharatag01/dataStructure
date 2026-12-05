/*
 * Problem : Reverse array in place
 * Pattern : Two pointers (swap from both ends)
 * Time    : O(n)   Space: O(1)
 * Edge    : null, empty, 1 element, even and odd length
 * Mistake : used left == right as stop condition; correct is left < right
 Brute force- take the elements from last and go till 0 and put in second array 
 */

import java.util.Objects;

public void reverseArray(int[] arr) {
    Objects.requireNonNull(arr, "Array must not be null");

    int left = 0, right = arr.length - 1;
    while (left < right) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
}
