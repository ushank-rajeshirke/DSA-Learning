public class Prefix_array {
        public static void Pre(int numbers[]) {
        int CurrSum=0;
        int maxSum=Integer.MIN_VALUE;
        // #Creation of prefix array
        int prefix[] = new int[numbers.length];

        // Calculate the prefix array 
        prefix[0] = numbers[0];
        for(int i =1;i<prefix.length;i++){
            prefix[i] = prefix[i-1] +numbers[i];
        }
        for(int i=0;i<numbers.length;i++) {
            int start = i;
            for(int j=i;j<numbers.length;j++) {
                int end = j;
                CurrSum= start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

                    if(maxSum<CurrSum) {
                        maxSum=CurrSum;

                    }
                    
                }
               
             }
        System.out.println("Maximum Subarray:"+maxSum);

    }
    // System.out.println("Total number of pairs:"+tp);


    public static void main(String[] args) {
        
        int numbers[] = {1,-2,6,-1,3};
        Pre(numbers);

    }
}
