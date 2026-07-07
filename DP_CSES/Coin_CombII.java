import java.util.*;

public class Coin_CombII
{
    public static void main(String[] args) 
    {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int x=sc.nextInt();
       int[] coins=new int[n];
       for(int i=0;i<n;i++)
       {
        coins[i]=sc.nextInt();
       }
       int[][] dp=new int[n+1][x+1];

       // lets define the dp state
       //q-> no of distinct ways to form sum x with coins 
       /*
       dp[i][k]=no of ways to acheive sum k from coin i onwards without using prev coin
       trans state-> you can either use the coin or skip it but cant come back to it
        */
       int mod=(int)1e9+7;
       for(int i=0;i<=n;i++)
       {
        dp[i][0]=1;
       }
       for(int i=n-1;i>=0;i--)
       {
              for(int sum=1;sum<=x;sum++)
              {
                int skip=dp[i+1][sum];
                int pick=0;
                if(coins[i]<=sum)
                {
                     pick=dp[i][sum-coins[i]];
                }
                dp[i][sum]=(pick+skip)%mod;
              }
       }
    System.out.print(dp[0][x]);
    }
}