import java.util.Scanner;
public class sample {
    public static void main(String[] args) {
       Scanner s=new Scanner(System.in);
       int n=s.nextInt();
    // for(int i=0;i<=n;i++)
    // {
    //     for(int j=0;j<n-i-1;j++)
    //     {
    //         System.out.print(" ");
    //     }
    //     char ans='A';
    //     int breakpoint=(2*i+1)/2;
    //     for(int j=1;j<=2*i+1;j++)
    //     {
    //         System.out.print(ans);
    //         if(j<=breakpoint)
    //         {
    //             ans=(char)(ans+1);
    //         }
    //         else{
    //             ans=(char)(ans-1);
    //         }
    //     }
    //      for(int j=0;j<n-i-1;j++)
    //     {
    //         System.out.print(" ");
    //     }
     
    //     System.out.println();
    // }
    // char ans='E';
    // for(int i=0;i<n;i++)
    // {
        
    //     for(char ans=(char)('E'-i);ans<='E';ans++)
    //     {
    //         System.out.print(ans);
    //     }
    //     System.out.println();
    // }
    //
//   
for(int i=1;i<=n;i++)
{
    for(int j=1;j<=n;j++)
    {
        if (i==1||i==n||j==1||j==n) {
            System.out.print("*");
        }
        else{
            System.out.print(" ");
        }

    }
    System.out.println();
}
    }
}