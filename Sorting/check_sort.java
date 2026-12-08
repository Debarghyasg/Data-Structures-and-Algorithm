import java.util.Scanner;
class check{
    boolean checksort(int[] arr,int n){
        int start=arr[0];
        for(int i=1;i<arr.length;i++){
            
                if (arr[i]<=arr[i-1]){
                    start=i-1;

                    return false;

                }

            }
            return true;

        }


    }





public class check_sort {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of term in arrays:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.print("Enter the terms of arrays:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        check obj=new check();
        System.out.println(obj.checksort(arr,n));

        
        


    }
    }

