public class bubblesort {
    public static void main(String[] args) {
         int nums[]={13,46,24,52,20,9};
         int n=nums.length;
         int sw=0;
         for(int i=n-1;i>=1;i--){

            for(int j=0;j<i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                    sw=1;
                }
            }
            if(sw==0) break;
         }
         for(int i:nums){
            System.out.print(i+" ,");
         }
    }
}
