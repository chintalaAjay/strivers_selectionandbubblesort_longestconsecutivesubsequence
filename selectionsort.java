public class selectionsort {
    public static void main(String[] args) {
        // System.out.println("hi");
        int nums[]={13,46,24,52,20,9};
        int n=nums.length;
        for(int i=0;i<n;i++){
            int idx=i;
            for(int j=i;j<n;j++){

                if(nums[idx]>nums[j]){
                    idx=j;
                }
            }
            int temp=nums[i];
            nums[i]=nums[idx];
           nums[idx]=temp;

        }
        for(int i:nums){
            System.out.print(i+" ");
        }

    }
}
