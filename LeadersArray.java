import java.util.*;

public class LeadersArray {
  public static void main(String args[]) {
    int[] nums={-3, 4, 5, 1, -4, -5};
    List<Integer> anss= new ArrayList<>();
    anss.add(nums[nums.length-1]);
    int maxi=nums[nums.length-1];
    for(int i=nums.length-2;i>=0;i--)
    {
        if(nums[i]<=maxi) continue;
        else
        {
            anss.add(nums[i]);
            maxi=nums[i];
        }
    }
    Collections.reverse(anss);
    
    for(int i=0;i<anss.size();i++)
    {
        System.out.print(anss.get(i)+" ");
    }
}
}