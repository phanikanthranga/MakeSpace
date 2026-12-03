public class CheckPalindrome 
{

  public static boolean isPalindrome(String str) 
  {
        if (str == null) 
        {
            return false;
        }

        int left = 0;
        int right = str.length() - 1;

        while (left < right) 
        {
            // Skip non-alphanumeric characters from the left
            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) 
            {
                left++;
            }

            // Skip non-alphanumeric characters from the right
            while (left < right && !Character.isLetterOrDigit(str.charAt(right))) 
            {
                right--;
            }

            // Compare all characters case-insensitively
            if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) 
            {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) 
    {
        String[] testCases = 
        {
            "malayalam",                      // true (simple palindrome)
            "A man, a plan, a canal: Panama", // true (ignores spaces, punctuation, and case)
            "No 'x' in Nixon",                // true (mixed case and punctuation)
            "53835",                          // true (numeric palindrome)
            "   ",                            // true (only spaces)
            "",                               // true (empty string)
            "phani",                          // false (not a palindrome)
            null                              // false (null check)
        };

        for (String test : testCases) 
        {
            System.out.printf("\"%s\" -> %b%n", test, isPalindrome(test));
        }
    }
}
