public class BruteForce {
    public static void main(String[] args) {
        int[] arr = {101 , 205 , 301 , 205 , 405 , 101 , 501};
        System.out.println("Duplicate IDs : ");

        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1 ; j < arr.length ; j++){
                if(arr[i] == arr[j]){
                    System.out.println(arr[i] + "");
                    break ;
                }
            }
        }
    }
    
}

//Time complexity : O(N²)
//Space complexity :O(1)
