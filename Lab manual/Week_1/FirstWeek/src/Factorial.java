public class Factorial {
    static void main(String[] args) {
        int n=5;
        int ans=factorial(n);
    }
    public static int factorial(int n) {
        // code here
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }
}
