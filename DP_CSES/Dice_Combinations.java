import java.util.*;

public class Dice_Combinations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int MOD=(int)1e9+7;
        int sum=0;
        int arr[]=new int[n+1];
        arr[0]=1;
        for(int i=0;i<=n;i++)
        {
              for(int j=1;j<=6;j++)
              {
                if(j<=i)
                {
                    arr[i]=(arr[i]+arr[i-j])%MOD;
                }
              }
        }

      System.out.print(arr[n]);
    }
}
