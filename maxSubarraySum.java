//Max Sum Subarray of size K

import java.util.Scanner;

public class maxSubarraySum {

    public int subArray(){
        Scanner sc = new Scanner(System.in);
        // yeh isliye kiye h jisse user se input le sake.
        int m = sc.nextInt();
        int[] arr = new int[m];
        for(int i=0; i<m; i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int left = 0;
        int right = k-1;
        int sum = 0;
        int n = arr.length;
        int res = Integer.MIN_VALUE;
        for(int i=left; i<= right; i++){
            sum += arr[i];
        }
        res = sum;
        while ( right<n){
            left++ ;
            right++;
            if(right == n)
                break;
            sum = sum - arr[left -1] + arr[right];
            res = Math.max(res,sum);
        }
        return res;
    }
    public static void main(String [] args){
        maxSubarraySum obj = new maxSubarraySum();
        System.out.println(obj.subArray());

    }
}
