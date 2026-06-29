public class longestconsecutivesubsequence {
    public static void main(String[] args) {
        int nums[]={102,4,100,1,101,3,2,1,1};
        int n=nums.length;
        int l=0;
        for(int i=0;i<n;i++){
            int c=0;
            int k=nums[i];
            while(lsearch(nums, k) ){
                k++;
                c++;
                l=Math.max(c,l);
            }
        }
        System.out.println(l);
    }
    public static boolean lsearch(int nums[],int target){
        for(int i:nums){
            if(i==target){
                return true;
            }
        }
        return false;
    }
}
