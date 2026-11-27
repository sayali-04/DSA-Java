package Arrays;

import java.util.HashMap;

public class MajorityElement {

    //bruteforce
    // public static int majorityElement(int nums[]){
    //     for(int i=0;i<nums.length;i++){
    //         int count=0;
    //         for(int j=0;j<nums.length;j++){
    //             if(nums[i]==nums[j]){
    //                 count++;
    //             }

    //             if(count>nums.length/2){
    //                 return nums[i];
    //             }
    //         }
    //     }
    //     return -1;
    // }

    //better apporach
   public static int majority(int nums[]){
    HashMap <Integer,Integer> map=new HashMap<>();

    for(int i=0;i<nums.length;i++){

        if(map.containsKey(nums[i])){
            map.put(nums[i], map.get(nums[i]) + 1);
        }else{
            map.put(nums[i],1);
        }

        if(map.get(nums[i])>nums.length/2){
          
          return nums[i];
        }
    }
    return -1;
   }

    public static void main(String[] args) {
        int nums[]={2,2,3,3,1,2,2};

        // System.out.println(majorityElement(nums));
         System.out.println(majority(nums));
    }
    
}
