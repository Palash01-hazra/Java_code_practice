import java.util.*;
public class Main {
    public static int[] removeDup(int[] arr){
        Set<Integer> set=new LinkedHashSet<>();
        for(int x:arr) set.add(x);
        int[] res=new int[set.size()];
        int i=0;
        for(int x:set) res[i++]=x;
        return res;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,1};
        System.out.println(Arrays.toString(removeDup(arr)));
    }
}
