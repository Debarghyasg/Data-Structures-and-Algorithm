class leftrotatebyd{
    int[] leftrotatebyd1(int[] arr,int d){
        int size=arr.length-d;
        int[] temp=new int[d];
        for(int i=0;i<d;i++){
            temp[i]=arr[i];
        }
        for(int i=d;i<arr.length;i++){
            arr[i-d]=arr[i];
        }
        int j=0;
        for(int i=size;i<arr.length;i++){
            arr[i]=temp[j];
            j++;
        }
        return arr;
    }
}




public class left_rotate_by_Dplace {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        int d=2;
        leftrotatebyd obj=new leftrotatebyd();
        int res[]=obj.leftrotatebyd1(arr,d);
                for(int i=0;i<arr.length;i++){
            System.out.print(res[i]);
        }


    }
}
