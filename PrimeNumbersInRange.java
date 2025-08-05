import java.util.Scanner;
public class PrimeNumbersInRange {
    public static void main(String [] args){
        System.out.println("Start ");
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        System.out.println("End ");
        int end=sc.nextInt();
        for(int i=start; i<=end; i++){
            int count=0;
            for(int j=2; j<=end; j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==1){
                System.out.println(
                        i
                );
            }
        }
    }
}
