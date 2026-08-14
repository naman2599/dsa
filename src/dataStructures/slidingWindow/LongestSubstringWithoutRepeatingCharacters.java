package dataStructures.slidingWindow;

import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {
//    Given a string s, find the length of the longest substring without duplicate characters.
//
//    Input: s = "abcabcbb"
//    Output: 3
//    Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
//
//    Input: s = "bbbbb"
//    Output: 1
//    Explanation: The answer is "b", with the length of 1.
//
//    Input: s = "pwwkew"
//    Output: 3
//    Explanation: The answer is "wke", with the length of 3.
//    Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

    //recognize pattern
    //longest substring

    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> mp = new HashMap<>();
        int l=0, maxLen =0;
        for(int r=0;r<s.length();r++){
            char c = s.charAt(r);
            mp.put(c, mp.getOrDefault(c, 0)+1);
            while(mp.get(c)>1){
                mp.put(s.charAt(l), mp.get(s.charAt(l))-1);
                l++;
            }
            maxLen = Math.max(maxLen, r-l+1);
        }
        return maxLen;
    }
}
