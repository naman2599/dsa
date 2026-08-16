package dataStructures.slidingWindow;

import java.util.HashMap;

public class FruitIntoBaskets {
//    You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array fruits where fruits[i] is the type of fruit the ith tree produces.
//    You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:
//    You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on the amount of fruit each basket can hold.
//    Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
//    Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
//    Given the integer array fruits, return the maximum number of fruits you can pick.
//
//    Input: fruits = [1,2,1]
//    Output: 3
//    Explanation: We can pick from all 3 trees.
//
//    Input: fruits = [0,1,2,2]
//    Output: 3
//    Explanation: We can pick from trees [1,2,2].
//    If we had started at the first tree, we would only pick from trees [0,1].

    //recognise
    //read rules, is says only 2 type of fruits allowed and we need maximum number

    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int l=0, ans = 0;
        for(int r=0;r<fruits.length;r++){
            mp.put(fruits[r], mp.getOrDefault(fruits[r], 0)+1);
            while(mp.size()>2){
                mp.put(fruits[l],mp.get(fruits[l])-1);
                if(mp.get(fruits[l])==0){
                    mp.remove(fruits[l]);
                }
                l++;
            }
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}
