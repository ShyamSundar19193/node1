
import java.util.*;
public class file2 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
       while(t>0){
         int n=sc.nextInt();
         int res[]=new int[n];
         int count=0;
         
         for(int i=0;i<n;i++){
             res[i]=sc.nextInt();

         }
         long sum=0;
         for(int i=0;i<n;i++){
             if(count==1 && res[i]%2!=0){
                 break;
             }
              if(res[i]%2!=0){
                 count++;
             }
              sum+=res[i];
         }
         if(sum%2==0){
             System.out.println(0);
         }
         else{
             System.out.println(sum);
         }
         t--;

       }

    }
}
