import java.util.*;
public class RevNum {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=reverse(n);
        System.out.println("Ans: "+ans);
    }
    public static int reverse(int x) {
        long rev=0;
        while(x!=0){
            long rem=x%10;
            rev=rev*10+rem;
            x/=10;
        }
        if(rev>Integer.MAX_VALUE || rev<Integer.MIN_VALUE){
            return 0;
        }
        return (int)rev;
    }
}
