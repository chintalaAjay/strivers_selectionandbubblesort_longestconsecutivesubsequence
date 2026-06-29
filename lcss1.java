import java.util.Arrays;

public class lcss1 {
    public static void main(String[] args) {
        int nums[]={102,4,100,1,101,3,2,1,1};
        int n=nums.length;
        Arrays.sort(nums);
        int len=1;
        int curr=0;
        int least=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]-1==least){
                curr++;
                least=nums[i];
            }
           else if(nums[i]!=least){
                curr=1;
                least=nums[i];
           }
         len=Math.max(len,curr);
        }
        System.out.println(len);

    }
}
