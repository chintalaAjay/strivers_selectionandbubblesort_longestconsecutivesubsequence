import java.util.HashSet;

public class lcss2 {
    public static void main(String[] args) {
        int nums[]={102,4,100,1,101,3,2,1,1};
        HashSet<Integer>set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int len=1;
        for(int i:set){
            int curr=1;
            if(!set.contains(i-1)){
                i=i+1;
                while(set.contains(i)){
                    curr++;
                    i++;
                }
            }
            len=Math.max(curr, len);
        }
        System.out.println(len);
    }
}
