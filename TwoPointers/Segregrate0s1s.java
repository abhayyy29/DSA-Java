package TwoPointers;

public class Segregrate0s1s {
    public void segregrate(int[] arr){
        int i =0;
        int j  = arr.length - 1;

        while(i  < j){
            if(arr[i] == 0){
                i++;
            }else if (arr[j] == 1 ){
                j--;
            }else{
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int [] arr = {0,1,0,1,0,1,1,0,0,1};
        Segregrate0s1s ab =  new Segregrate0s1s();
        ab.segregrate(arr);
        

    }
}
