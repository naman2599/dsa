package dataStructures.slidingWindow;

import java.util.Arrays;

public class PermutationInString {
//    Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.
//    In other words, return true if one of s1's permutations is the substring of s2.
//
//    Input: s1 = "ab", s2 = "eidbaooo"
//    Output: true
//    Explanation: s2 contains one permutation of s1 ("ba").
//
//    Input: s1 = "ab", s2 = "eidboaoo"
//    Output: false

    //recognize
    //A permutation of s1 is just any rearrangement of the same characters with the same frequency counts,
    // contiguous in s2.So the question secretly becomes: "does any contiguous window in s2 of length len(s1)
    // have the exact same character-frequency map as s1?"

    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if(n2<n1) return false;
        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for(int i=0;i<n1;i++){
            count1[s1.charAt(i)-'a']++;
            count2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(count1, count2)) return true;
        for(int i=n1;i<n2;i++){
            //Sliding window
            count2[s2.charAt(i)-'a']++;
            count2[s2.charAt(i-n1)-'a']--;

            if(Arrays.equals(count1, count2)) return true;
        }
        return false;
    }
}
