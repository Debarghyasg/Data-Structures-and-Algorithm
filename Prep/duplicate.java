

class main2{
    int main3(int[] arr){
        int index=1;
        int i=0;
        if(arr.length==0){
            return 0;
        }
        for(int j=1;j<arr.length;j++){
            if(arr[j]!=arr[i]){
                arr[i+1]=arr[j];
                index++;
                i++;

            }

            }
            return index;
        }
    }



class duplicate {
    public static void main(String[] args) {
        int[] arr={1,1,2,2,3,4,55};
        main2 obj=new main2();
        int c=obj.main3(arr);
        System.out.println(c);
    }
}