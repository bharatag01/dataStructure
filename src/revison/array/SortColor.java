/** check nikhil lohia video 
  ths is also called dutch national flag problem 
  for case 1 which is middle -> no swap only middle ++
  for case 0 swap with middle ++, start++;
  for case 2 swap  , end --
    **/

public void sortColors(int[] nums) {
    int low = 0, mid = 0, high = nums.length - 1;

    while (mid <= high) {
        if (nums[mid] == 0) {
            swap(nums, low, mid);
            low++;
            mid++;
        } else if (nums[mid] == 1) {
            mid++;
        } else {                       // nums[mid] == 2
            swap(nums, mid, high);
            high--;                    // mid stays: the value that came from the right is unchecked
        }
    }
}

private void swap(int[] nums, int i, int j) {
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
}
