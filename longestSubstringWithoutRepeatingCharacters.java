package DSA;

import java.util.Arrays;

public class LongestSubstringWithoutRepeating {
    public static int longestSubstringWithoutRepeatingCharacters(String string){

        int lengthOfString = string.length();

        //Hash array to mark the characters (took size 256 because all total number of character can be 256).
        int[] hash = new int[256];

        //mark every index with -1
        Arrays.fill(hash,-1);

        int left = 0;
        int right = 0;
        int maximumLength = 0;

        while(right<lengthOfString){
            char currentCharacter = string.charAt(right);

            //checking if current character is already present in hash array
            if(hash[currentCharacter]!=-1){
                left = Math.max(left,hash[currentCharacter]+1);
            }
            hash[currentCharacter] = right;
            maximumLength = Math.max(maximumLength,right-left+1);
            right++;
        }
        return maximumLength;

    }
    public static void main(String[] args) {

        System.out.println(longestSubstringWithoutRepeatingCharacters("abcabcbb"));
    }
}
