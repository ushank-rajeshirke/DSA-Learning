public class Pairs_in_array {

    public static void printpair(int numbers[]) {
        int tp=0;

        for(int i = 0;i<numbers.length;i++) {
            int curr = numbers[i];
            for(int j= i+1;j<numbers.length;j++) {

                System.out.print("("+ curr + "," + numbers[j] + ")");
                tp++;
            }
            System.out.println();
           
        }
         System.out.println("Total number of pairs:" +tp);

    }
    public static void main(String[] args) {

        int numbers[] = {2,3,5,6,7};
        printpair(numbers);

        
    }
    
}
