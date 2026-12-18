public class Largest_array {


    public static int Largest(int numbers[]) {

        int largest= Integer.MIN_VALUE;
        int smallest=Integer.MAX_VALUE;

        for(int i=0;i<numbers.length;i++) {

            if(largest<numbers[i]) {
                largest=numbers[i];
            }
            if(smallest>numbers[i]) {
                smallest=numbers[i];
            }

            
        }
        System.out.println("Smallest Value is:" +smallest);
        return largest;



    }
 public static void main(String[]args) {

    int numbers[] ={2,5,8,10,15};
    System.out.println("Largest number in an array :" + Largest(numbers) );


    }
    
}
