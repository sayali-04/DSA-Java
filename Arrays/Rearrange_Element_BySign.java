package Arrays;

import java.util.Arrays;

public class Rearrange_Element_BySign {

    public static int[] rearrangeElement(int nums[]){
    int posIndex=0;
    int negIndex=1;
    int ans[]=new int[nums.length];

    for(int i=0;i<nums.length;i++){
        if(nums[i]>0){
            ans[posIndex]=nums[i];
            posIndex+=2;
        }else if(nums[i]<0){
            ans[negIndex]=nums[i];
            negIndex+=2;
        }
    }
    return ans;
}

    public static void main(String[] args) {
        int nums[]={3,1,-2,-5,2,-4};
        int res[]=rearrangeElement(nums);
        System.out.println(Arrays.toString(res));
    }
    
}
