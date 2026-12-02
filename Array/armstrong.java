import java.util.*;
class armstrong1{
    int armstrong2(int n){
        int original=n; //123
        int temp1=original; //123
        int z=temp1;
        int sum=0;
        int temp=0;
        int digit=0;
        while(temp1>0){
            digit++;
            temp1=temp1 / 10;
            
        }
        while(z>0){
            int rem=z%10; 
            sum+=(int) Math.pow(rem,digit);
            z=z/10;

        }
        return sum;
    }
}


public class armstrong{
    public static void main(String[] args){
        int a=153;
        armstrong1 obj=new armstrong1();
        int res=obj.armstrong2(a);
        if(res==a){
            System.out.println("Armstrong");

        }
        else{
            System.out.println("Not Armstrong");
        }
        


    }
}