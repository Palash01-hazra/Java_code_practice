public class Main {
    public static int largest(int[] arr) {
        int max=arr[0];
        for(int x:arr){
            if(x>max) max=x;
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr={1,8,3,4};
        System.out.println(largest(arr));
    }
}
