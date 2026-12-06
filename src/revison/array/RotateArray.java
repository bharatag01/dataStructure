import java.util.Objects;

/*
 * Problem : Rotate array right by k, in place
 * Pattern : Reverse whole, then reverse first k, then reverse rest
 * Time    : O(n)   Space: O(1)
 * Edge    : null, empty (k % 0 throws), k = 0, k = n, k > n, negative k
 * Mistakes: forgot k % n; wrote `throws` instead of `throw new`; wrote `=` instead of `==`
 */
public class RotateArray {

    public void rotate(int[] arr, int k) {
        Objects.requireNonNull(arr, "Array must not be null");
        if (k < 0) {
            throw new IllegalArgumentException("k must be non-negative");
        }

        int n = arr.length;
        if (n == 0) {
            return;
        }

        k %= n;
        if (k == 0) {
            return;
        }

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    private void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
