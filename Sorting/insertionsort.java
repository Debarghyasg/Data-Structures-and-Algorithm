class insert {
    int[] insert1(int[] arr, int n) {
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        return arr;
    }
}

public class insertionsort {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = {5, 2, 6, 4, 1};
        insert obj = new insert();
        int[] res = obj.insert1(arr, n);

        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }
}