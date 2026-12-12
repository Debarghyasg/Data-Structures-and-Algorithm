class left1{
    int[] left2(int[] arr){
        int temp=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
        return arr;
    }
}

public class left_rotate_array_by1 {
    public static void main(String[] args){
        int[] arr={1,2,3,4,5};
        left1 obj=new left1();
        int[] res=obj.left2(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(res[i]);
        }
    }
}
