public class FindMaxProduct {

  public static long maxProduct(int[] nums) 
  {
        if (nums == null || nums.length < 2) 
        {
            throw new IllegalArgumentException("Array must contain at least 2 elements");
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int num : nums) 
        {
            // Update the two largest values in the array
            if (num > max1) 
            {
                max2 = max1;
                max1 = num;
            } 
            else if (num > max2) 
            {
                max2 = num;
            }

            // Update the two loweest values in the array
            if (num < min1) 
            {
                min2 = min1;
                min1 = num;
            } 
            else if (num < min2) 
            {
                min2 = num;
            }
        }

        // Cast to long before multiplication to prevent integer overflow
        long maxPositiveProduct = (long) max1 * max2;
        long maxNegativeProduct = (long) min1 * min2;

        return Math.max(maxPositiveProduct, maxNegativeProduct);
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 5, -3, 7, -9, 2};
        System.out.println(maxProduct(arr1)); // Output: 35 (5 * 7)

        int[] arr2 = {-8, -7, 1, 6, 3};
        System.out.println(maxProduct(arr2)); // Output: 56 (-8 * -7)
    }
}
