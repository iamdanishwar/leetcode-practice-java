class Solution {
    public boolean isPalindrome(String s) {
        
        if(s.length() == 0 || s.length() == 1) return true;
        
        
        int n = s.length();
        int i = 0;
        int j = n -1;

        while (i < j) {
            char left = s.charAt(i);
            char right = s.charAt(j);

            if (!Character.isLetterOrDigit(left)) {
                i++;
            } else if (!Character.isLetterOrDigit(right)) {
                j--;
            } else {
                if (Character.toLowerCase(left) != Character.toLowerCase(right)) {
                    return false;
                }
                i++;
                j--;
            }
        }

        return true;
        

    }
}