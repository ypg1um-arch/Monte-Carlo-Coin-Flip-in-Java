import java.lang.*;
import java.util.*;
import java.io.*;
public class MonteCarlo{
    double random;int heads, tails;int n;
    double rand(){
        return Math.random();
    }

    void todo(){
        System.out.println("Enter number of times simulation will run...");
        Scanner in=new Scanner(System.in);
        n=in.nextInt();
        if(n<1){
            System.out.println("Input Error!Retry\nProgram Terminated");
            System.exit(0);
        }
        for(int i=1;i<=n;i++){
            if(rand()<=0.5){heads=heads+1;System.out.println("Heads  "+heads+" heads "+tails+" tails");}
            else{tails=tails+1;System.out.println("Tails  "+heads+" heads "+tails+" tails");}
        }
        System.out.println("(Based on data)Probability of heads= "+(double)((double)heads/(double)n));
        System.out.println("(Based on data)Probability of tails= "+(double)((double)tails/(double)n));
    }

    public static void main(String[]args){
        MonteCarlo c1=new MonteCarlo();
        c1.todo();
    }
}