class movezero1{
    int[] movezero2(int[] arr,int n){
        int count=0;
        int[] temp=new int[n];
        int j=0;
        for(int i=0;i<arr.length;i++){
            
            if(arr[i]!=0){

            temp[j]=arr[i]; 
            j++;   


            }
            else{
                count++;
                
            }
        }
        for(int i=count;i<arr.length;i++){
            temp[i]=0;
        }

        return temp;
    }
}

public class movezero {
    public static void main(String[] args){
        int[] arr={1,2,0,0,5,0,4,0};
        int n=arr.length;
        movezero1 obj=new movezero1();
        int[] res=obj.movezero2(arr,n);
         for(int i=0;i<arr.length;i++){
            System.out.print(res[i]);
        }
               
    }
    
}
