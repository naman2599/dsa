package dataStructures.slidingWindow;

import java.util.ArrayList;
import java.util.List;

public class FindKClosestElements {
//    Given a sorted integer array arr, two integers k and x, return the k closest integers to x in the array. The result should also be sorted in ascending order.
//
//    An integer a is closer to x than an integer b if:
//
//            |a - x| < |b - x|, or
//|a - x| == |b - x| and a < b
//
//
//
//    Input: arr = [1,2,3,4,5], k = 4, x = 3
//
//    Output: [1,2,3,4]
//
//    Input: arr = [1,1,2,3,4,5], k = 4, x = -1
//
//    Output: [1,1,2,3]

    //recognize
    //Recognition signal for this variant: "find k elements/closest to X" + sorted array + you're
    // removing the worst candidates rather than searching for a valid range. That's your cue to
    // shrink from both ends rather than slide one window across.

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<k;i++){
            list.add(arr[i]);
        }
        for(int i=k;i<arr.length;i++){
            if(Math.abs(arr[i-k]-x) > Math.abs(arr[i]-x)){
                list.remove(Integer.valueOf(arr[i - k]));
                list.add(arr[i]);
            }
        }
        return list;
    }

//    Imp learning
//    Because arr[i-k] is an int primitive, and List<Integer> has two overloaded remove methods:
//
//    remove(int index) — removes the element at that index
//    remove(Object o) — removes the first occurrence of that value
//
//    When you pass a raw int, Java's overload resolution picks remove(int index) — it treats your value as an index, not the number you're trying to delete. So list.remove(arr[i-k]) tries to remove whatever element sits at position arr[i-k] in the list, which is almost certainly the wrong element (or throws IndexOutOfBoundsException if that index doesn't exist).
//
//            That's exactly why the line you did write correctly uses Integer.valueOf(arr[i - k]) — boxing the int into an Integer object forces the compiler to resolve to remove(Object o) instead, so it now searches for and removes the actual value.
//
//            Quick way to remember: list.remove(5) on a List<Integer> removes index 5. list.remove(Integer.valueOf(5)) removes the value 5. Classic Java gotcha, worth knowing cold for interviews.
//
}
